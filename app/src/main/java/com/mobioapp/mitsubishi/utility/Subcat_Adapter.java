package com.mobioapp.mitsubishi.utility;

import java.util.ArrayList;
import java.util.HashMap;

import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.mobioapp.mitsubishi.R;
import com.squareup.picasso.Picasso;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class Subcat_Adapter extends BaseAdapter{
	
	
	
	private Context context;
    private ArrayList<HashMap<String, String>> announcements;
    ArrayList<DataClass> jsonList = new ArrayList<DataClass>();
	ImageView subcat_imageview;

    LayoutInflater inflater;
    public static TextView name;
    

    
    

	public Subcat_Adapter(Context context,
                          ArrayList<DataClass> jsonList) {
		
		this.context = context;
		this.announcements = announcements;
        this.jsonList = jsonList;

	}

	@Override
	public int getCount() {
		// TODO Auto-generated method stub
		return jsonList.size();
	}

	@Override
	public Object getItem(int arg0) {
		// TODO Auto-generated method stub
		return arg0;
	}

	@Override
	public long getItemId(int arg0) {
		// TODO Auto-generated method stub
		return arg0;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		
		if (inflater == null) {
			inflater = (LayoutInflater) context
					.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		}
		
		if (convertView == null) {

            convertView = inflater.inflate(R.layout.subcatname,parent, false);
                    
        }

		int size_width = (int) context.getResources().getDimension(R.dimen.image_size_width);
		int size_height = (int) context.getResources().getDimension(R.dimen.image_size_height);

			subcat_imageview = (ImageView) convertView.findViewById(R.id.subcat_imageview);
			name = (TextView) convertView.findViewById(R.id.textViewsubCat);
			name.setTypeface(Typeface.createFromAsset(context.getAssets(),
                "font/BebasNeue Bold.ttf"));
			name.setText(jsonList.get(position).getSubcat_name());
		Picasso.with(context).load(jsonList.get(position).getSubcat_photo()).placeholder(R.drawable.s2).error(R.drawable.s2).into(subcat_imageview);

		
		 return convertView;
		
	}

}
