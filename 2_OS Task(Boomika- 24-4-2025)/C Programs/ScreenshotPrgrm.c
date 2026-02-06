#include <stdio.h>
#include <windows.h>

int SaveBitmapToFile(HBITMAP hBitmap, char* filename){
    FILE* file = fopen(filename, "wb");
    BITMAP bitmap;
    // retrieve the instance of an bitmap object.
    GetObject(hBitmap, sizeof(BITMAP), &bitmap);

    // Calculating the memory size of the bitmap.
    // The total size in bytes is calculated by multiplying the number of pixels (width * height) by the number of bytes per pixel (bpp / 8).
    DWORD size = (bitmap.bmWidth * bitmap.bmHeight) * (bitmap.bmBitsPixel / 8);
    
    // Allocating global memory for it. 
    HANDLE handle = GlobalAlloc(GHND, size);

    // structure contains information about the dimensions and color format of a bitmap.
    BITMAPINFOHEADER bi;
    bi.biSize = sizeof(BITMAPINFOHEADER);
    bi.biWidth = bitmap.bmWidth;
    bi.biHeight = bitmap.bmHeight;
    bi.biPlanes = 1;
    bi.biBitCount = bitmap.bmBitsPixel;
    bi.biCompression = BI_RGB;
    bi.biSizeImage = 0;
    bi.biXPelsPerMeter = 0;
    bi.biYPelsPerMeter = 0;
    bi.biClrUsed = 0;
    bi.biClrImportant = 0;

    HDC hdc = GetDC(NULL);
    // It retrieves the bits of the specified compatible bitmap and copies them into a buffer as a DIB(Device independent bitmap) using the specified format.
    GetDIBits(hdc, hBitmap, 0, bitmap.bmHeight, GlobalLock(handle), (BITMAPINFO*)&bi, DIB_RGB_COLORS);
    ReleaseDC(NULL, hdc);

    // structure contains information about the file that contains a bitmap such as type, size, layout.
    BITMAPFILEHEADER bfh;
    bfh.bfType = 0x4D42;
    bfh.bfSize = sizeof(BITMAPFILEHEADER) + sizeof(BITMAPINFOHEADER) + size;
    bfh.bfReserved1 = 0;
    bfh.bfReserved2 = 0;
    bfh.bfOffBits = sizeof(BITMAPFILEHEADER) + sizeof(BITMAPINFOHEADER);

    // bitmap file info write into the file
    // 1 refers to how many items of the given size to write.
    fwrite(&bfh, sizeof(BITMAPFILEHEADER), 1, file);
    // bitmap info such as width, height into the file
    fwrite(&bi, sizeof(BITMAPINFOHEADER), 1, file);
    // lock the memory for the bitmap into the file.
    fwrite(GlobalLock(handle), size, 1, file);

    GlobalUnlock(handle); // release the lock on memory
    GlobalFree(handle); // Frees the specified global memory object and invalidates its handle.
    fclose(file); // close the file

    return 1;
}

int main(){
    // GetSystemMetrices is the windows API function which is used to ask the information about the system configuration to the windows operating system
    // It is used to get the dimensions(height and width) of the screen in pixels.
    int width = GetSystemMetrics(SM_CXSCREEN);
    int height = GetSystemMetrics(SM_CYSCREEN);

    // HDC is the handle to the Device Context. Device context is a data structure used to store the information about the device's graphical output.
    HDC hdc = GetDC(NULL); // GetDc gets the device context of the window screen, null refers to the entire screen
    HDC hdc_mem = CreateCompatibleDC(hdc);
    HBITMAP bitmap = CreateCompatibleBitmap(hdc, width, height);
    HGDIOBJ hOldBitmap = SelectObject(hdc_mem, bitmap);

    // This function copies the rectangle block of pixels from the specified source device context into a destination device context.
    BOOL bitBlt = BitBlt(hdc_mem, 0, 0, width, height, hdc, 0, 0, SRCCOPY);
    if (!bitBlt)
    {
        SelectObject(hdc_mem, hOldBitmap);
        DeleteObject(bitmap);
        DeleteDC(hdc_mem);
        ReleaseDC(NULL, hdc);
        return 0;
    }

    int saveBitmap = SaveBitmapToFile(bitmap, "screenshotImage.bmp");
    if (!saveBitmap)
    {
        return 0;
    }
    
    SelectObject(hdc_mem, hOldBitmap);
    DeleteObject(bitmap);
    DeleteDC(hdc_mem);
    ReleaseDC(NULL, hdc);
    return 1;
    
}