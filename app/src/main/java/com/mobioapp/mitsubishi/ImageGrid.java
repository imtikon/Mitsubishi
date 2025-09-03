package com.mobioapp.mitsubishi;

import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.squareup.picasso.Picasso;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;


import java.util.ArrayList;

public class ImageGrid extends Fragment {

    GridView gridView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.imagegrid_image, container, false);

        gridView = (GridView) rootView.findViewById(R.id.gridView2);

        gridView.setAdapter(new MyCustomAdapter(getActivity(), MitsuBishiApp.jsonListImage));

        gridView.setOnItemClickListener(new OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int pos,
                                    long arg3) {


                Intent i = new Intent(getActivity(), PiccasoClick.class);
                i.putExtra("pos", pos);
                i.putExtra("title", MitsuBishiApp.toolbar_title.getText().toString());
                startActivity(i);



            }
        });


        return rootView;
    }

    public class MyCustomAdapter extends BaseAdapter {
        private final LayoutInflater inf;
        int[] imm;
        ArrayList<DataClass> _jsonList;
        Context activity;


        public MyCustomAdapter(Context activity, ArrayList<DataClass> jsonList) {
            // TODO Auto-generated constructor stub

            this.activity = activity;
            this._jsonList = jsonList;
            inf = LayoutInflater.from(getActivity());

        }

        @Override
        public int getCount() {
            // TODO Auto-generated method stub
            return _jsonList.size();
        }

        @Override
        public Object getItem(int position) {
            // TODO Auto-generated method stub
            return _jsonList.get(position);
        }

        @Override
        public long getItemId(int position) {
            // TODO Auto-generated method stub
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ImageView imageView;

            View v = convertView;

            if (convertView == null) {

                v = inf.inflate(R.layout.grid_image_list_item, null);

            }
            imageView = (ImageView) v.findViewById(R.id.imageViewGrid);
            int size_width = (int) activity.getResources().getDimension(R.dimen.image_size_width);
            int size_height = (int) activity.getResources().getDimension(R.dimen.image_size_height);

            System.out.println("under"+_jsonList.get(position).getSubcat_photo_gallery_thumb_img());
            Picasso.with(activity).load(_jsonList.get(position).getSubcat_photo_gallery_thumb_img()).resize(size_width, size_height).placeholder(R.drawable.s2).error(R.drawable.s2).into(imageView);

            return v;

        }

    }

}
