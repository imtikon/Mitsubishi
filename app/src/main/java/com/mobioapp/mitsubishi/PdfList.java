package com.mobioapp.mitsubishi;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;


import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;
import com.koushikdutta.ion.ProgressCallback;

import android.app.PendingIntent;
import android.graphics.Typeface;
import android.support.v4.app.NotificationCompat.Builder;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.app.Fragment;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

public class PdfList extends Fragment{


    ListView lv;
    int boxState[];
    String des []= new String [] {Environment.getExternalStorageDirectory().getAbsolutePath()+"/1.pdf",Environment.getExternalStorageDirectory().getAbsolutePath()+"/2.pdf",Environment.getExternalStorageDirectory().getAbsolutePath()+"/3.pdf"};
    String download_file_url[] = new String[]{"http://mobioapp.net/apps/shuvo/shuvo.pdf", "http://www.archive.org/download/Martyrs.pdf/Martyrs_text.pdf","http://mobioapp.net/apps/shuvo/arunav.pdf"};
    String names[] = new String[]{
            "PDF 1",
            "PDF 2",
            "PDF 3",
            "PDF 4",
            "PDF 5",
            "PDF 6",
    };


    String[] pdflist;
    Builder builder;
    File file2 = null;
    File file = null;
    ConnectionDetector cd;
    String path= null;
    ImageView iv,ivDown;
    int id = 1;
    private NotificationManager mNotifyManager;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.pdflist,container, false);
        return rootView;

    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onViewCreated(view, savedInstanceState);
        cd = new ConnectionDetector(getActivity());
        lv = (ListView) view.findViewById(R.id.pdflistt);
        lv.setAdapter(new MyCustoAdapter(MitsuBishiApp.jsonListBrochure));

       /* builder = new AlertDialog.Builder(
                getActivity());*/


        //pd.show();

        lv.setOnItemClickListener(new OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, final int pos,
                                    long arg3) {
                // TODO Auto-generated method stub




                File folder = new File(Environment.getExternalStorageDirectory() + "/.MitsubishiCarPdf/");
                File noMediaFile = new File(folder + "/.nomedia");


                boolean success = true;
                if (!folder.exists()) {
                    success = folder.mkdirs();

                    try {
                        noMediaFile.createNewFile();
                    } catch (IOException e){
                        e.printStackTrace();
                    }

                }
                if (success) {
                    // Do something on success
                    path = Environment.getExternalStorageDirectory().getAbsolutePath()+"/.MitsubishiCarPdf/"+MitsuBishiApp.jsonListBrochure.get(pos).getSubcat_details_brochure_title() + ".pdf";
                } else {
                    // Do something else on failure
                    Toast.makeText(getActivity(), "External Memory not accessible", Toast.LENGTH_SHORT).show();
                }


                file = new File(path);

                if(file.exists())
                {
                    Uri path = Uri.fromFile(file);
                    Intent intent = new Intent();
                    intent.setAction(android.content.Intent.ACTION_VIEW);
                    intent.setDataAndType(path, "application/pdf");
                    startActivity(intent);
                }

                else {


                    downloadFile(MitsuBishiApp.jsonListBrochure.get(pos).getSubcat_details_brochure_download_link(), path, pos);


                }




            }
        });



    }


    void downloadFile(final String src, final String dest , final int pos) {

        final ProgressDialog progressDialog = new ProgressDialog(
                getActivity());
        progressDialog.setTitle(getResources()
                .getString(R.string.alert_title11));
        progressDialog.setMessage(getResources().getString(R.string.alert_title12));
        // method stub

        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        //progressDialog.show();


        if (cd.isConnectingToInternet()) {


            new AlertDialog.Builder(getActivity())
                    .setTitle("File Download")


                    .setMessage(
                            "Do you want to download the File?")
                    .setPositiveButton(android.R.string.yes,
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog,
                                                    int which) {
                                    //do your thing here
                                    //progressDialog.setMessage(getResources().getString(R.string.alert_msg25));
                                    //progressDialog.show();
                                    mNotifyManager = (NotificationManager) getActivity().getSystemService(Context.NOTIFICATION_SERVICE);
                                    builder = new NotificationCompat.Builder(getActivity());
                                    builder.setTicker("Download starting...").setContentTitle(MitsuBishiApp.jsonListBrochure.get(pos).getSubcat_details_brochure_title()+" Brochure Download")
                                            .setContentText("Download in progress").setWhen(0)
                                            .setSmallIcon(R.drawable.dl);

                                    Ion.with(getActivity())
                                            .load(src)
                                            .progressHandler(new ProgressCallback() {
                                                public void onProgress(long downloaded, long total) {

                                                    //onPreExecute...
                                                    //mBuilder.setProgress(100, 0, false).setWhen(0);
                                                    mNotifyManager.notify(id, builder.build());
                                                    builder.setProgress((int) total, (int) downloaded, false);


                                                    System.out.println("" + downloaded + " / " + total);

                                                    float d = Float.parseFloat(downloaded + "");
                                                    float t = Float.parseFloat("" + total);
                                                    float per = (d / t) * 100;
                                                    System.out.println("" + per);
                                                    //int p = Integer.parseInt(per+"");
                                                    int p = Math.round(per);
                                                    int newDownloaded = Math.round(d / 1000);
                                                    int newTotal = Math.round(t / 1000);
                                                    //onProgressUpdate
                                                    builder.setContentText(newDownloaded + " KB" + " / " + newTotal + " KB");
                                                    //mBuilder.setProgress(100, 5, true);
                                                    //mNotifyManager.notify(fileLength, mBuilder.build());
                                                    builder.setOngoing(true);
                                                    builder.setAutoCancel(false);
                                                    mNotifyManager.notify(id, builder.build());


                                                /*progressDialog.setMessage(getResources()
                                                                .getString(R.string.alert_msg25)
                                                );
*/
                                                }
                                            }).write(new File(dest))
                                            .setCallback(new FutureCallback<File>() {

                                                @Override
                                                public void onCompleted(Exception e, File file) {
                                                    // download done...
                                                    //progressDialog.dismiss();

                                                    builder.setContentText("Download complete");
                                                    // Removes the progress bar
                                                    builder.setProgress(0, 0, false);
                                                    mNotifyManager.notify(id, builder.build());

                                                    // do stuff with the File or error

                                                    Uri path = Uri.fromFile(file);

                                                    Intent notificationIntent = new Intent(android.content.Intent.ACTION_VIEW);
                                                    notificationIntent.setDataAndType(path, "application/pdf");
                                                    notificationIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                                            Intent.FLAG_ACTIVITY_SINGLE_TOP );


                                                    PendingIntent intent = PendingIntent.getActivity(getActivity(), 0,
                                                            notificationIntent, 0);

                                                    builder.setContentIntent(intent);
                                                    builder.setAutoCancel(true);
                                                    mNotifyManager.notify(id, builder.build());

                                                    lv.setAdapter(new MyCustoAdapter(MitsuBishiApp.jsonListBrochure));
                                                }
                                            });



                                }
                            })
                    .setNegativeButton(android.R.string.no,
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog,
                                                    int which) {
                                    // do nothing
                                }
                            }).setIcon(R.drawable.dlbook)
                    .show();
        } else {
            Toast.makeText(getActivity(), "No Internet!", Toast.LENGTH_SHORT).show();
        }


    }

    public class MyCustoAdapter extends BaseAdapter{
        private final LayoutInflater inf;
        String[] names;
        int[] i;
        ArrayList<DataClass> jsonlist;



        public MyCustoAdapter(ArrayList<DataClass> jsonlist) {
            // TODO Auto-generated constructor stub
            this.jsonlist = jsonlist;
            inf = LayoutInflater.from(getActivity());

        }

        @Override
        public int getCount() {
            // TODO Auto-generated method stub
            //return names.length;
            return jsonlist.size();
        }

        @Override
        public Object getItem(int position) {
            // TODO Auto-generated method stub
            return position;
        }

        @Override
        public long getItemId(int position) {
            // TODO Auto-generated method stub
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View v= convertView;


            final String childText = jsonlist.get(position).getSubcat_details_brochure_title();
            v=inf.inflate(R.layout.pdflayout,null);

            TextView tt=(TextView)v.findViewById(R.id.pdftext);
            tt.setTypeface(Typeface.createFromAsset(getActivity().getAssets(),"font/BebasNeue Bold.ttf"));
            ivDown = (ImageView)v.findViewById(R.id.pdfimgdown);
            tt.setText(jsonlist.get(position).getSubcat_details_brochure_title());
            String path;

            path = Environment.getExternalStorageDirectory().getAbsolutePath()+"/.MitsubishiCarPdf/"+jsonlist.get(position).getSubcat_details_brochure_title() + ".pdf";
            Log.e("PDF Path",path);
            File file = new File(path);
            if (file.exists()) {
                ivDown.setImageResource(R.drawable.icon_success);
            } else {
                ivDown.setImageResource(R.drawable.dl);
            }

            return v;
        }

    }

}
