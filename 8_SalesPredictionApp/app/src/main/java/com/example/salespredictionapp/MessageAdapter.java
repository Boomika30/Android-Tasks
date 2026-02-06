package com.example.salespredictionapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private ArrayList<Message> messageList;
    static final int SENDER = 0;
    static final int RECEIVER = 1;

    public MessageAdapter(Context context, ArrayList<Message> messageList){
        this.context = context;
        this.messageList = messageList;
    }

    @Override
    public int getItemViewType(int position) {
        return messageList.get(position).getType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == SENDER){
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sender_message, parent, false);
            return new SenderViewHolder(view);
        }else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.receiver_message, parent, false);
            return new ReceiverViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof SenderViewHolder){
            SenderViewHolder senderViewHolder = (SenderViewHolder) holder;
            senderViewHolder.txt_sender_message.setText(messageList.get(position).getMessage());
        }else if (holder instanceof ReceiverViewHolder){
            ReceiverViewHolder receiverViewHolder = (ReceiverViewHolder) holder;
            receiverViewHolder.txt_receiver_message.setText(messageList.get(position).getMessage());
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    public class SenderViewHolder extends RecyclerView.ViewHolder{
        TextView txt_sender_message;
        public SenderViewHolder(View itemView){
            super(itemView);
            txt_sender_message = itemView.findViewById(R.id.sender_text);
        }
    }

    public class ReceiverViewHolder extends RecyclerView.ViewHolder{
        TextView txt_receiver_message;
        public ReceiverViewHolder(View itemView){
            super(itemView);
            txt_receiver_message = itemView.findViewById(R.id.receiver_text);
        }
    }
}
