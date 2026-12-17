package com.example.assignment2.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.assignment2.R;
import com.example.assignment2.data.LearningResource;

import java.util.List;

/**
 * Custom BaseAdapter for the GridView on the Resources tab.
 * Uses the ViewHolder pattern to recycle grid cells.
 */
public class ResourceAdapter extends BaseAdapter {

    private final Context context;
    private final List<LearningResource> items;

    public ResourceAdapter(Context context, List<LearningResource> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public LearningResource getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_resource, parent, false);
            holder = new ViewHolder();
            holder.tvInitial = convertView.findViewById(R.id.tvResourceInitial);
            holder.tvTitle = convertView.findViewById(R.id.tvResourceTitle);
            holder.tvCategory = convertView.findViewById(R.id.tvResourceCategory);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        LearningResource item = getItem(position);
        holder.tvInitial.setText(item.getTitle().substring(0, 1));
        holder.tvTitle.setText(item.getTitle());
        holder.tvCategory.setText(item.getCategory());
        return convertView;
    }

    private static class ViewHolder {
        TextView tvInitial, tvTitle, tvCategory;
    }
}
