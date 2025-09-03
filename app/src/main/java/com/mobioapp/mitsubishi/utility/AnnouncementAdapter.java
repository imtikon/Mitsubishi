package com.mobioapp.mitsubishi.utility;

import java.util.ArrayList;
import java.util.HashMap;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.mobioapp.mitsubishi.R;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;


public class AnnouncementAdapter extends BaseAdapter {

	private Context context;
	private ArrayList<HashMap<String, String>> announcements;
	DisplayImageOptions options;
	ImageLoader imageLoader;
	int pos;
	Dialog mDialog,m;
	Activity activity;
	Button close;
	LayoutInflater inflater;

	public AnnouncementAdapter(Context context,
			ArrayList<HashMap<String, String>> announcement, Activity activity) {
		this.activity = activity;
		this.context = context;
		announcements = announcement;
		imageLoader = ImageLoader.getInstance();
		imageLoader.init(ImageLoaderConfiguration.createDefault(context));
		options = new DisplayImageOptions.Builder()
				.showImageOnLoading(R.drawable.car)
				.imageScaleType(ImageScaleType.NONE)
				.showImageForEmptyUri(R.drawable.car)
				.showImageOnFail(R.drawable.car).cacheInMemory(true)
				.cacheOnDisc(true).considerExifParams(true)
				.bitmapConfig(Bitmap.Config.RGB_565).build();

	}

	@Override
	public int getCount() {

		return announcements.size();
	}

	@Override
	public Object getItem(int position) {

		return announcements.get(position);
	}

	@Override
	public long getItemId(int arg0) {

		return arg0;
	}

	@Override
	public View getView(final int position, View convertView, ViewGroup parent) {

		if (inflater == null) {
			inflater = (LayoutInflater) context
					.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		}

		if (convertView == null) {

			convertView = inflater.inflate(R.layout.notification_list_item,
					parent, false);
		}

		TextView title = (TextView) convertView
				.findViewById(R.id.notification_textView1);
		title.setTypeface(Typeface.createFromAsset(context.getAssets(),
				"font/BebasNeue Bold.ttf"));
		TextView desc = (TextView) convertView.findViewById(R.id.timeTextView);
		desc.setLines(3);
		TextView time = (TextView) convertView
				.findViewById(R.id.date_textView2);
		time.setTypeface(Typeface.createFromAsset(context.getAssets(),
				"font/BebasNeue Bold.ttf"));

		HashMap<String, String> map = announcements.get(position);

		/*//boolean isTablet = context.getResources().getBoolean(R.bool.isTablet);
		if (!isTablet) {
			desc.setMaxLines(3);
			desc.setEllipsize(TruncateAt.END);
		} else {
			desc.setText(map.get("details").toString());
		}*/

		desc.setText(map.get("details").toString());
		title.setText(map.get("title").toString());
		time.setText(map.get("human_date").toString());

		ImageView img = (ImageView) convertView.findViewById(R.id.ann_image);

		imageLoader.displayImage(map.get("thumbs"), img, options, null);

		convertView.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View v) {

				mDialog = new Dialog(context);
				mDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
				mDialog.getWindow().setBackgroundDrawable(
						new ColorDrawable(Color.parseColor("#f2f2f2")));
				// mDialog.getWindow().setBackgroundDrawableResource(R.drawable.bg_dialog);

				// mDialog.getWindow().setBackgroundDrawable(new
				// ColorDrawable(Color.parseColor("#80000000")));

				mDialog.setContentView(R.layout.dialog1);
				//m.setContentView(R.layout.dialog2);
				mDialog.setCancelable(true);

				Button close = (Button) mDialog.findViewById(R.id.closeBtn);
				close.setTypeface(Typeface.createFromAsset(context.getAssets(),
						"font/BebasNeue Bold.ttf"));
				close.setOnClickListener(new OnClickListener() {
					public void onClick(View v) {
						mDialog.dismiss();
					}
				});

				HashMap<String, String> map = announcements.get(position);

				TextView text = (TextView) mDialog
						.findViewById(R.id.tv_foodName1);
				text.setText(map.get("title").toString());
				text.setTypeface(Typeface.createFromAsset(context.getAssets(),
						"font/BebasNeue Bold.ttf"));
				TextView text2 = (TextView) mDialog
						.findViewById(R.id.tv_food_desc1);
				/*
				 * LinearLayout layout = (LinearLayout)
				 * mDialog.findViewById(R.id.thumbnail1);
				 * layout.setVisibility(View.GONE);
				 */

				text2.setText(map.get("details").toString());
				text2.setTypeface(Typeface.createFromAsset(context.getAssets(),
						"font/BebasNeue Bold.ttf"));
				text2.setMovementMethod(new ScrollingMovementMethod());
				  /*TextView text3 = (TextView) mDialog.findViewById(R.id.tv_food_price1);
				  text3.setVisibility(View.GONE);*/
                    final ImageView image = (ImageView) mDialog.findViewById(R.id.list_image1);
				  //image.setVisibility(View.GONE);
				  /*imageLoader.displayImage(map.get("medium").toString(), image,
				  options, null);*/

                    final ImageView imagee = (ImageView) mDialog.findViewById(R.id.list_image2);
                try{
                	imagee.setVisibility(View.VISIBLE);
                	
                    Picasso.with(context)
                            .load(map.get("full").toString())
                            .error(R.drawable.car)
                            .into(image, new Callback() {

                                @Override
                                public void onSuccess() {
                                    // TODO Auto-generated method stub
                                	
                                	
                                	imagee.setVisibility(View.INVISIBLE);
                                	
                                }

                                @Override
                                public void onError() {
                                    // TODO Auto-generated method stub
                                	//imagee.setVisibility(View.VISIBLE);
                                }
                            });
                }catch(IllegalArgumentException e){
                    e.printStackTrace();
                    image.setImageResource(R.drawable.car);
                    //image.setVisibility(View.GONE);
                   // imagee.setVisibility(View.VISIBLE);
                }


				mDialog.show();
			}
		});

		return convertView;
	}
}
