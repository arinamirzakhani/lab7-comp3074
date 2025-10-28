package com.example.labweek8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.List;

public class BookAdapter extends BaseAdapter {

    public interface OnDeleteClickListener { void onDeleteClick(Book book); }
    public interface OnEditClickListener   { void onEditClick(Book book);   }

    private final Context context;
    private List<Book> data;
    private final OnDeleteClickListener deleteListener;
    private final OnEditClickListener editListener;

    public BookAdapter(Context context, List<Book> data,
                       OnDeleteClickListener deleteListener,
                       OnEditClickListener editListener) {
        this.context = context;
        this.data = data;
        this.deleteListener = deleteListener;
        this.editListener = editListener;
    }

    public void setData(List<Book> newData) {
        this.data = newData;
        notifyDataSetChanged();
    }

    @Override public int getCount() { return data == null ? 0 : data.size(); }
    @Override public Book getItem(int position) { return data.get(position); }
    @Override public long getItemId(int position) { return data.get(position).id; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder h;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_book, parent, false);
            h = new ViewHolder();
            h.title = convertView.findViewById(R.id.tvTitle);
            h.subtitle = convertView.findViewById(R.id.tvSubtitle);
            h.btnDelete = convertView.findViewById(R.id.btnDelete);
            h.btnEdit = convertView.findViewById(R.id.btnEdit);
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        Book b = getItem(position);
        h.title.setText(b.title);
        h.subtitle.setText(b.author + " • " + b.genre + " • " + b.year);

        h.btnDelete.setOnClickListener(v -> {
            if (deleteListener != null) deleteListener.onDeleteClick(b);
        });

        h.btnEdit.setOnClickListener(v -> {
            if (editListener != null) editListener.onEditClick(b);
        });

        return convertView;
    }

    static class ViewHolder {
        TextView title, subtitle;
        ImageButton btnDelete, btnEdit;
    }
}
