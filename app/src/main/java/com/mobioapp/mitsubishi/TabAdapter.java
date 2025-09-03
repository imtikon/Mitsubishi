package com.mobioapp.mitsubishi;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;


public class TabAdapter extends FragmentPagerAdapter {

    private final String[] TITLES = { "QUICK SPEC", "VIDEO", "PHOTO GALLERY", "QUOTATION REQUEST", "SHOWROOM LOCATION", "DOWNLOAD BROCHURE" };

	public TabAdapter(FragmentManager fm) {
		super(fm);
		
	}

	
	@Override
	public CharSequence getPageTitle(int position) {

        return TITLES[position];
	}



	@Override
	public Fragment getItem(int index) {
		switch (index) {
        case 0:
            // Top Rated fragment activity
        	return new ListColor();
        case 1:
            // Games fragment activity
        	return new VideoGrid();
        case 2:
            // Movies fragment activity
        	return new ImageGrid();
           
        case 3:
        	return new Query();
        	
        case 4:
        	return new MapShow();

        case 5:
            return new PdfList();
        }
		
		
			
 
        return null;
		
		
		
		 
	}

	
	
	

	@Override
	public int getCount() {
		// TODO Auto-generated method stub
        return TITLES.length;
		
	
	}
	
	
}
