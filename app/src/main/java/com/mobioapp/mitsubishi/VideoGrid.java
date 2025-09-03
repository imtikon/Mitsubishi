package com.mobioapp.mitsubishi;


import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.mobioapp.mitsubishi.utility.ConnectionDetector;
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
import android.widget.Toast;

import java.util.ArrayList;

public class VideoGrid extends Fragment {

    GridView gridView;
    ConnectionDetector cd;


    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onViewCreated(view, savedInstanceState);

        gridView = (GridView) view.findViewById(R.id.gridView2);

        cd = new ConnectionDetector(getActivity());
        gridView.setAdapter(new MyCustomAdapter(getActivity(), MitsuBishiApp.jsonListVideo));
        gridView.setOnItemClickListener(new OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int pos,
                                    long arg3) {


               if (cd.isConnectingToInternet()) {

                   Intent i = new Intent(getActivity(), VideoLandscape.class);
                   i.putExtra("pos", pos);
                   i.putExtra("title", MitsuBishiApp.toolbar_title.getText().toString());
                   startActivity(i);

                } else {


                   Toast.makeText(getActivity(),"No Internet",Toast.LENGTH_SHORT).show();


               }

                // TODO Auto-generated method stub




            }
        });
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.imagegrid_image, container, false);
        return rootView;
    }


    public class MyCustomAdapter extends BaseAdapter {

        final LayoutInflater inf;
        ArrayList<DataClass> _jsonList;
        int array[];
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
            Picasso.with(activity).load(_jsonList.get(position).getSubcat_details_video_image()).resize(size_width, size_height).placeholder(R.drawable.s2).error(R.drawable.s2).into(imageView);

            return v;

        }

    }


}
