package com.example.logbook3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class AvatarAdapter extends BaseAdapter {
    private Context context;
    private int[] avatarRes;
    private int selectedIndex = -1;

    public AvatarAdapter(Context context, int[] avatarRes) {
        this.context = context;
        this.avatarRes = avatarRes;
    }

    @Override
    public int getCount() {
        return avatarRes.length;
    }

    @Override
    public Object getItem(int i) {
        return avatarRes[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        ImageView iv = new ImageView(context);
        iv.setImageResource(avatarRes[i]);
        iv.setPadding(8, 8, 8, 8);
        iv.setLayoutParams(new ViewGroup.LayoutParams(200, 200));
        iv.setScaleType(ImageView.ScaleType.CENTER_CROP);

        if (i == selectedIndex) {
            iv.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
        } else {
            iv.setBackgroundResource(0);
        }

        return iv;
    }

    public void setSelectedIndex(int index) {
        selectedIndex = index;
        notifyDataSetChanged();
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }
}
