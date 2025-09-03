package com.mobioapp.mitsubishi;


import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ExpandableListView.OnChildClickListener;
import android.widget.ExpandableListView.OnGroupClickListener;
import android.widget.ExpandableListView.OnGroupExpandListener;
import android.widget.ImageView;
import android.widget.TextView;

import com.mobioapp.mitsubishi.JsonData.DataClass;

import java.util.ArrayList;


public class ListColor extends Fragment {

    ExpandableListView el;
    int lastExpandedPosition = 0;


    int[] i = {R.drawable.engine_white, R.drawable.performance_white, R.drawable.power_white, R.drawable.break_white, R.drawable.milege_white, R.drawable.sale_white , R.drawable.sale_white , R.drawable.sale_white , R.drawable.sale_white, R.drawable.sale_white , R.drawable.sale_white , R.drawable.sale_white , R.drawable.sale_white ,R.drawable.sale_white};

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.listcolor, container, false);
        System.out.println("View oncreate view");
        return v;
    }


    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        el = (ExpandableListView) view.findViewById(R.id.expandableListView1);
        el.setAdapter(new ExpandableListAdapter(MitsuBishiApp.jsonList, i));
        el.setGroupIndicator(null);

        el.setOnGroupClickListener(new OnGroupClickListener() {

            @SuppressWarnings("null")
            @Override
            public boolean onGroupClick(ExpandableListView parent, View v,
                                        int groupPosition, long id) {

                return false;
            }


        });

        el.setOnChildClickListener(new OnChildClickListener() {

            @Override
            public boolean onChildClick(ExpandableListView parent, View v,
                                        int groupPosition, int childPosition, long id) {
                // TODO Auto-generated method stub
                return true;
            }
        });


        el.setOnGroupExpandListener(new OnGroupExpandListener() {

            @Override
            public void onGroupExpand(int groupPosition) {

                if (lastExpandedPosition != -1
                        && groupPosition != lastExpandedPosition) {
                    el.collapseGroup(lastExpandedPosition);
                }
                lastExpandedPosition = groupPosition;

            }
        });

    }


    public class ExpandableListAdapter extends BaseExpandableListAdapter {

        private final LayoutInflater inf;
        private int[] i;
        ArrayList<DataClass> jsonlist;
        ImageView imggg;

        public ExpandableListAdapter(ArrayList<DataClass> jsonlist, int[] i) {

            this.jsonlist = jsonlist;
            this.i = i;
            inf = LayoutInflater.from(getActivity());
        }

        @Override
        public int getGroupCount() {
            //return groups.length;

            return this.jsonlist.size();
        }

        public int getICount() {


            return i.length;
        }

        @Override
        public int getChildrenCount(int groupPosition) {

            //return children[groupPosition].length;

            return 1;
        }

        @Override
        public Object getGroup(int groupPosition) {
            //return groups[groupPosition];
            // return groupPosition;
            return null;
        }

        public Object getI(int groupPosition) {
            return i[groupPosition];
        }

        @Override
        public Object getChild(int groupPosition, int childPosition) {
            // return children[groupPosition][childPosition];
            return null;
        }

        @Override
        public long getGroupId(int groupPosition) {
            return groupPosition;
        }

        @Override
        public long getChildId(int groupPosition, int childPosition) {
            return childPosition;
        }

        @Override
        public boolean hasStableIds() {
            return false;
        }


        @Override
        public View getChildView(int groupPosition, final int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {

            ViewHolder holder;
            final String childText = jsonlist.get(groupPosition).getSubcat_details_quickspec_details();
            View v = convertView;
            if (convertView == null) {
                convertView = inf.inflate(R.layout.expandtxtview, parent, false);
                holder = new ViewHolder();
                holder.text = (TextView) convertView.findViewById(R.id.lblListItem);
                holder.text.setTypeface(Typeface.createFromAsset(getActivity().getAssets(), "font/BebasNeue Bold.ttf"));
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            holder.text.setText(childText);
            return convertView;


        }

        @Override
        public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
            String headerTitle = jsonlist.get(groupPosition).getSubcat_details_quickspec_title();
            ViewHolder holder;

            View v = convertView;


            if (convertView == null) {
                convertView = inf.inflate(R.layout.carimage, parent, false);
                holder = new ViewHolder();
                holder.text = (TextView) convertView.findViewById(R.id.textView1);
                holder.text.setTypeface(Typeface.createFromAsset(getActivity().getAssets(), "font/BebasNeue Bold.ttf"));
                holder.image = (ImageView) convertView.findViewById(R.id.imageView1);

                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }
            holder.text.setText(headerTitle);
            holder.image.setImageResource((Integer) getI(groupPosition));


            imggg = (ImageView) convertView.findViewById(R.id.imageViewcarplus);
            int imageResourceId = isExpanded ? R.drawable.rm
                    : R.drawable.rp;
            imggg.setImageResource(imageResourceId);

            return convertView;
        }

        @Override
        public boolean isChildSelectable(int groupPosition, int childPosition) {
            return true;
        }

        private class ViewHolder {
            public ImageView image;
            TextView text;
        }


    }


}
 
	
	
	


