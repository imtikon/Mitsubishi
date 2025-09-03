package com.mobioapp.mitsubishi;


import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;

import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.Display;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.MyMarker;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import java.io.File;
import java.io.IOException;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class MapShow extends Fragment implements LocationListener {



	final int RQS_GooglePlayServices = 1;
    private GoogleMap googleMap;

    double src_lat = 23.762322;
    double src_long = 90.388495;

    double dest_lat = 23.778968;
    double dest_long = 90.416529;

    double[] dest_lat_collections = {23.751786, 22.367068};
    double[] dest_long_collections = {90.367366, 91.824709};
    MarkerOptions markerOptions;
    LocationManager manager;
    Location location;
    View frag;
    static int trackGps = 0;
    long diffSeconds = 0;
    long diffMinutes = 0;
    long diffHours = 0;
    long diffDays = 0;
    ImageView getDirection;
    Marker myMarker = null, myMark = null;
    String timeF;
    long days = 0;
    ImageView im;
    long diff = 0;
    int showTracker = 0;
    ConnectionDetector cd;
    String cityName;
    String title = "Nando`s Bangladesh";
    ArrayList<DataClass> jsonListmap = new ArrayList<DataClass>();

    //String loc = MitsuBishiApp.jsonListShowroomLocation.get(MitsuBishiApp.p+1).getShowroom_details();




    public static String[] snippetText = {

            MitsuBishiApp.jsonListShowroomLocation.get(0).getShowroom_details(),
            MitsuBishiApp.jsonListShowroomLocation.get(1).getShowroom_details(),
            //MitsuBishiApp.jsonListShowroomLocation.get(1).getShowroom_details()
    };

    String selectedText = "";

    private ArrayList<MyMarker> mMyMarkersArray = new ArrayList<MyMarker>();
    private HashMap<Marker, MyMarker> mMarkersHashMap;


    private View view;
    Boolean isGPSEnabled, isNetworkEnabled;
    //ArrayList<LatLng> markerPoints;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        //View view = inflater.inflate(R.layout.fragment_showroom_locator_activity, container, false);

        //markerPoints = new ArrayList<LatLng>();


        jsonListmap = MitsuBishiApp.jsonListShowroomLocation;

        Log.e("Size", "____________"+MitsuBishiApp.jsonListShowroomLocation.get(0).getShowroom_details());


        if (view != null) {
            ViewGroup parent = (ViewGroup) view.getParent();
            if (parent != null)
                parent.removeView(view);
        }
        try {
            view = inflater.inflate(R.layout.map, container, false);
        } catch (InflateException e) {
        /* map is already there, just return view as it is */
        }


        getDirection = (ImageView) view.findViewById(R.id.getDriveDirection);
        LinearLayout layout = (LinearLayout) view.findViewById(R.id.lay);


        if (googleMap == null) {
            googleMap = ((SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.mappp)).getMap();
        }

        frag = view.findViewById(R.id.mappp);
        frag.setVisibility(View.INVISIBLE);
        im = (ImageView) view.findViewById(R.id.neg);


        cd = new ConnectionDetector(getActivity());


        googleMap.setMyLocationEnabled(false);

        manager = (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);

        Criteria criteria = new Criteria();
        String providerName = manager.getBestProvider(criteria, true);
        try {
            location = manager.getLastKnownLocation(providerName);

        }catch (Exception e){

            e.printStackTrace();
        }
        LatLng dhkLatlong = new LatLng(23.764850, 90.385634);

        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(dhkLatlong, 6.9f));

        setUpMap();

        try {
            // After getting current location set them into two variable

            src_lat = location.getLatitude();
            src_long = location.getLongitude();

            System.out.println("Longitude" + location.getLongitude() + "    "
                    + "Lattitude" + location.getLatitude());

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error");
        }


        if (cd.isConnectingToInternet()) {


            if(!manager.isProviderEnabled( LocationManager.GPS_PROVIDER)){


                buildAlertMessageNoGps();

            }

            else {

                im.setVisibility(View.GONE);
                frag.setVisibility(View.VISIBLE);

            }


        }

        else{


            getDirection.setVisibility(View.GONE);

        }
        getDirection.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View arg0) {
                // TODO Auto-generated method stub
                selectAvailAbleLocation();
                showTracker = 1;

                LatLng srcLatLng = new LatLng(src_lat, src_long);

                googleMap.animateCamera(CameraUpdateFactory.newLatLng(srcLatLng));

                myMark = googleMap.addMarker(new MarkerOptions()
                        .position(srcLatLng)
                        .title("Your Location")
                        .snippet("Bangladesh")
                        .icon(BitmapDescriptorFactory
                                .fromResource(R.drawable.yoularge)));



            }

            public void selectAvailAbleLocation() {

                Rect displayRectangle = new Rect();
                Window window = getActivity().getWindow();
                window.getDecorView().getWindowVisibleDisplayFrame(
                        displayRectangle);
                LayoutInflater inflater = LayoutInflater
                        .from(getActivity());
                View builderView = inflater.inflate(
                        R.layout.select_brach_location, null);
                builderView.setMinimumWidth((int) (displayRectangle.width() * 0.2f));
                builderView.setMinimumHeight((int) (displayRectangle.height() * 0.2f));
                AlertDialog.Builder builder = new AlertDialog.Builder(
                        getActivity());
                builder.setView(builderView);
                final AlertDialog alert = builder.create();

                alert.setCancelable(true);
                alert.setCanceledOnTouchOutside(true);

                Button branchOne, branchTow, branchThree;

                //TextView contact_us = (TextView) builderView.findViewById(R.id.sbranch);

                branchOne = (Button) builderView
                        .findViewById(R.id.buttonbranchOne);

                branchTow = (Button) builderView
                        .findViewById(R.id.buttonbranchTow);

                /*branchThree = (Button) builderView
                        .findViewById(R.id.buttonbranchThree);*/


                branchOne.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        changeLatLong(0);
                        alert.dismiss();
                    }
                });

                branchTow.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        changeLatLong(1);
                        alert.dismiss();
                    }
                });

               /* branchThree.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        changeLatLong(2);
                        alert.dismiss();
                    }
                });*/

                alert.show();
            }
        });
        // setUpMap();


        Log.e("Showroom Location",""+snippetText[0] + snippetText[1]);
        Log.e("size is", "____________"+MitsuBishiApp.jsonListShowroomLocation.size());

        return view;



    }


    private void buildAlertMessageNoGps() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage("Your GPS seems to be disabled, do you want to enable it?")
                .setCancelable(false)
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(final DialogInterface dialog,  final int id) {
                        startActivity(new Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS));
                        frag.setVisibility(View.VISIBLE);
                        getDirection.setVisibility(View.VISIBLE);
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    public void onClick(final DialogInterface dialog, final int id) {
                        dialog.cancel();
                        getDirection.setVisibility(View.GONE);
                    }
                });
        final AlertDialog alert = builder.create();
        alert.show();

    }


    private void changeLatLong(int branchNumber) {
        dest_lat = dest_lat_collections[branchNumber];
        dest_long = dest_long_collections[branchNumber];

        switch (branchNumber) {
            case 0:
                selectedText = MitsuBishiApp.jsonListShowroomLocation.get(0).getShowroom_details();
                break;

            case 1:
                selectedText = MitsuBishiApp.jsonListShowroomLocation.get(1).getShowroom_details();
                break;

            case 2:
                selectedText = snippetText[2];
                break;
        }

        Log.i("now", dest_lat + " " + dest_long);

        LatLng destLatLng = new LatLng(dest_lat, dest_long);

        if (myMarker != null) {
            myMarker.remove();
            Log.i("marker", "null");

        }

        googleMap.clear();

        plotMarkers(mMyMarkersArray);

        LatLng srcLatLng = new LatLng(src_lat, src_long);

        Geocoder geocoder = new Geocoder(getActivity(), Locale.getDefault());
        List<Address> addresses = null;
        try {
            addresses = geocoder.getFromLocation(src_lat, src_long, 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        cityName = addresses.get(0).getAddressLine(0);
        myMark = googleMap.addMarker(new MarkerOptions().position(srcLatLng)
                .title("Your Location").snippet("Bangladesh")
                .icon(BitmapDescriptorFactory.fromResource(R.drawable.yoularge)));

        // myMarker.showInfoWindow();
        connectAsyncTask _connectAsyncTask = new connectAsyncTask();
        _connectAsyncTask.execute();

        moveToMyLocation();
    }


    private void plotMarkers(ArrayList<MyMarker> markers) {

        if (markers.size() > 0) {
            for (MyMarker myMarker : markers) {

                // Create user marker with custom icon and other options
                MarkerOptions markerOption = new MarkerOptions()
                        .position(new LatLng(myMarker.getmLatitude(), myMarker
                                .getmLongitude()));
                markerOption.icon(BitmapDescriptorFactory
                        .fromResource(R.drawable.map_pointer_final));

                Marker currentMarker = googleMap.addMarker(markerOption);
                mMarkersHashMap.put(currentMarker, myMarker);

                googleMap.setInfoWindowAdapter(new MarkerInfoWindowAdapter());

                // moveToMyLocation();// Set the current location in the google
                // map
            }
        }
    }

    private void moveToMyLocation() {


            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(
                    dest_lat, dest_long), 12));



        long startTime = System.currentTimeMillis(); // get the system current
        // time into mili
        // seconds

		/*
         * Convert mili seconds into real time
		 */
        // t2.setText(v);
        diff = startTime;
        diffSeconds = diff / 1000 % 60;
        // Log.e("sec",String.valueOf(diffSeconds));
        diffMinutes = diff / (60 * 1000) % 60;
        // Log.e("Min",String.valueOf(diffMinutes));
        diffHours = diff / (60 * 60 * 1000) % 24;

        timeF = String.valueOf(diffHours) + ":" + String.valueOf(diffMinutes)
                + ":" + String.valueOf(diffSeconds);

        LatLng destLatLng = new LatLng(dest_lat, dest_long);

        Log.i("current pos", "latitude : " + destLatLng.latitude
                + "Longitude :" + destLatLng.longitude);

        // Enabling MyLocation in Google Map
        // myMap.setMyLocationEnabled(true);
        googleMap.getUiSettings().setZoomControlsEnabled(true);
        googleMap.getUiSettings().setCompassEnabled(true);
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        googleMap.getUiSettings().setAllGesturesEnabled(true);
        googleMap.setTrafficEnabled(true);

        // myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(srcLatLng,
        // 12));
        markerOptions = new MarkerOptions();

		/* Set the listener if user location is change and show user position */

        LocationListener listener = new LocationListener() {

            @Override
            public void onStatusChanged(String provider, int status,
                                        Bundle extras) {
                // TODO Auto-generated method stub

            }

            @Override
            public void onProviderEnabled(String provider) {
                // TODO Auto-generated method stub

            }

            @Override
            public void onProviderDisabled(String provider) {
                // TODO Auto-generated method stub

            }

            @Override
            public void onLocationChanged(Location location) {
                // TODO Auto-generated method stub

				/*
				 * manager = (LocationManager)
				 * getSystemService(Context.LOCATION_SERVICE); Criteria criteria
				 * = new Criteria(); String providerName =
				 * manager.getBestProvider(criteria, false); location =
				 * manager.getLastKnownLocation(providerName);
				 */

                if (showTracker == 1) {
                    src_lat = location.getLatitude();
                    src_long = location.getLongitude();
                    System.out
                            .print("myLOcation:::" + src_lat + " " + src_long);
                    LatLng srcLatLng = new LatLng(src_lat, src_long);

                    if (myMarker != null) {
                        myMarker.remove(); // Remove previous marker if do not
                        // use marker will show duplicate
                        Log.e("Marker", "Not Null");
                    }
                    // Set the current user position in the map and change if
                    // user go forward or backward
                    myMarker = googleMap.addMarker(new MarkerOptions()
                            .position(srcLatLng)
                            .title("Tracking")
                            .icon(BitmapDescriptorFactory
                                    .fromResource(R.drawable.yoularge)));
                    Log.e("Track", "Gps Change");

                }

            }
        };

        manager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0,
                listener);

        // Polyline line = myMap.addPolyline(new
        // PolylineOptions().add(srcLatLng,
        // destLatLng).width(5).color(Color.RED));

    }

    @SuppressLint("NewApi")
	private boolean isLarge() {
        Display display = getActivity().getWindowManager()
                .getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        int width = size.x;
        int height = size.y;
        Log.d("Screen", "width: " + width + " Height: " + height);
        return true;
    }

    @Override
    public void onResume() {
        // TODO Auto-generated method stub
        super.onResume();

        int resultCode = GooglePlayServicesUtil
                .isGooglePlayServicesAvailable(getActivity());

        if (resultCode == ConnectionResult.SUCCESS) {
			/*
			 * Toast.makeText(getApplicationContext(),
			 * "isGooglePlayServicesAvailable SUCCESS", Toast.LENGTH_LONG)
			 * .show();
			 */
        } else {
            GooglePlayServicesUtil.getErrorDialog(resultCode, getActivity(),
                    RQS_GooglePlayServices);
        }

        if (trackGps == 0) {
            if (!cd.isConnectingToInternet()) {
                im.setVisibility(View.VISIBLE);
                frag.setVisibility(View.GONE);
            } /*
			 * else { AlertDialog.Builder alrt = new AlertDialog.Builder(this);
			 * alrt.setTitle("GPS");
			 * alrt.setMessage("Please enable GPS to track your location");
			 *
			 * alrt.setPositiveButton("Cancel", new OnClickListener() {
			 *
			 * @Override public void onClick(DialogInterface arg0, int arg1) {
			 * // TODO Auto-generated method stub
			 * im.setVisibility(View.VISIBLE); frag.setVisibility(View.GONE);
			 * getDirection.setVisibility(View.INVISIBLE); trackGps = 0; }
			 *
			 * });
			 *
			 * alrt.setNegativeButton("Ok", new OnClickListener() {
			 *
			 * @Override public void onClick(DialogInterface arg0, int arg1) {
			 * // TODO Auto-generated method stub
			 *
			 * im.setVisibility(View.GONE); frag.setVisibility(View.VISIBLE);
			 * getDirection.setVisibility(View.VISIBLE); trackGps = 0;
			 *
			 * }
			 *
			 * });
			 *
			 * alrt.show(); }
			 */
        }

    }

    private class connectAsyncTask extends AsyncTask<Void, Void, Void> {
        private ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            // TODO Auto-generated method stub
            super.onPreExecute();
            progressDialog = new ProgressDialog(getActivity());
            progressDialog.setMessage("Fetching route, Please wait...");
            progressDialog.setIndeterminate(true);
            progressDialog.show();
        }

        @Override
        protected Void doInBackground(Void... params) {
            // TODO Auto-generated method stub
            fetchData();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            // TODO Auto-generated method stub
            super.onPostExecute(result);
            if (doc != null) {
                NodeList _nodelist = doc.getElementsByTagName("status");
                Node node1 = _nodelist.item(0);
                String _status1 = node1.getChildNodes().item(0).getNodeValue();
                if (_status1.equalsIgnoreCase("OK")) {
                    NodeList _nodelist_path = doc
                            .getElementsByTagName("overview_polyline");
                    Node node_path = _nodelist_path.item(0);
                    Element _status_path = (Element) node_path;
                    NodeList _nodelist_destination_path = _status_path
                            .getElementsByTagName("points");
                    Node _nodelist_dest = _nodelist_destination_path.item(0);
                    String _path = _nodelist_dest.getChildNodes().item(0)
                            .getNodeValue();
                    List<LatLng> directionPoint = decodePoly(_path);

                    PolylineOptions rectLine = new PolylineOptions().width(10)
                            .color(Color.RED);
                    for (int i = 0; i < directionPoint.size(); i++) {
                        rectLine.add(directionPoint.get(i));
                    }
                    // Adding route on the map
                    googleMap.addPolyline(rectLine);

                    // edit option TODO
                    markerOptions.position(new LatLng(dest_lat, dest_long));
                    markerOptions.draggable(true);
                    // myMap.addMarker(markerOptions);
                } else {
                    showAlert("Problem In Facing Gps Data. So  Unable to find the route");
                }

            } else {
                showAlert("Sorry,No Internet.Unable to find the route");
            }

            progressDialog.dismiss();

        }

    }

    Document doc = null;

    private void fetchData() {
        StringBuilder urlString = new StringBuilder();
        urlString
                .append("http://maps.google.com/maps/api/directions/xml?origin=");
        urlString.append(src_lat);
        urlString.append(",");
        urlString.append(src_long);
        urlString.append("&destination=");// to
        urlString.append(dest_lat);
        urlString.append(",");
        urlString.append(dest_long);
        urlString.append("&sensor=true&mode=driving");
        Log.d("url", "::" + urlString.toString());
        HttpURLConnection urlConnection = null;
        URL url = null;
        try {
            url = new URL(urlString.toString());
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");
            urlConnection.setDoOutput(true);
            urlConnection.setDoInput(true);
            urlConnection.connect();
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            doc = (Document) db.parse(urlConnection.getInputStream());// Util.XMLfromString(response);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (SAXException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private void showAlert(String message) {
        AlertDialog.Builder alert = new AlertDialog.Builder(
                getActivity());
        alert.setTitle("Error");
        alert.setCancelable(false);
        alert.setMessage(message);
        alert.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // TODO Auto-generated method stub

            }
        });
        alert.show();
    }

    private ArrayList<LatLng> decodePoly(String encoded) {
        ArrayList<LatLng> poly = new ArrayList<LatLng>();
        int index = 0, len = encoded.length();
        int lat = 0, lng = 0;
        while (index < len) {
            int b, shift = 0, result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;
            shift = 0;
            result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            LatLng position = new LatLng((double) lat / 1E5, (double) lng / 1E5);
            poly.add(position);
        }
        return poly;
    }

    @Override
    public void onLocationChanged(Location location) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onProviderDisabled(String provider) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onProviderEnabled(String provider) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {
        // TODO Auto-generated method stub

    }


    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; i++) {
                boolean success = deleteDir(new File(dir, children[i]));
                if (!success) {
                    return false;
                }
            }
        }

         return dir.delete();
    }


    public void setUpMap() {

        mMarkersHashMap = new HashMap<Marker, MyMarker>();
        mMyMarkersArray.add(new MyMarker(MitsuBishiApp.jsonListShowroomLocation.get(0).getShowroom_details(), "Dhaka Outlet",
                dest_lat_collections[0], dest_long_collections[0]));
        mMyMarkersArray.add(new MyMarker(MitsuBishiApp.jsonListShowroomLocation.get(1).getShowroom_details(), "Chittagong Outlet",
                dest_lat_collections[1], dest_long_collections[1]));
       /*mMyMarkersArray.add(new MyMarker(cityName, "My Location",
                src_lat, src_long));*/

        plotMarkers(mMyMarkersArray);
    }

    public class MarkerInfoWindowAdapter implements GoogleMap.InfoWindowAdapter {
        public MarkerInfoWindowAdapter() {
        }

        @Override
        public View getInfoWindow(Marker marker) {
			/*
			 * View v = getLayoutInflater() .inflate(R.layout.map_custom_info,
			 * null); return v;
			 */

            View v = getActivity().getLayoutInflater().inflate(R.layout.map_custom_info, null);


            try {

                MyMarker myMarker = mMarkersHashMap.get(marker);


                TextView markerLabel = (TextView) v
                        .findViewById(R.id.marker_label);

                TextView anotherLabel = (TextView) v
                        .findViewById(R.id.another_label);

                markerLabel.setText(myMarker.getmIcon());
                anotherLabel.setText(myMarker.getmLabel());
            } catch (Exception e) {

                e.printStackTrace();
            }
            return v;
        }

        @Override
        public View getInfoContents(Marker marker) {
			/*
			 * View v = getLayoutInflater() .inflate(R.layout.map_custom_info,
			 * null); try {
			 *
			 * MyMarker myMarker = mMarkersHashMap.get(marker);
			 *
			 * TextView markerLabel = (TextView) v
			 * .findViewById(R.id.marker_label);
			 *
			 * TextView anotherLabel = (TextView) v
			 * .findViewById(R.id.another_label);
			 *
			 * markerLabel.setText(myMarker.getmIcon());
			 * anotherLabel.setText(myMarker.getmLabel()); } catch (Exception e)
			 * { e.printStackTrace(); }
			 */
            return null;
        }
    }
	
	

}
