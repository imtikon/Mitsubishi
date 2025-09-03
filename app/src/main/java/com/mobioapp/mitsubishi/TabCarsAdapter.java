package com.mobioapp.mitsubishi;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;

import com.mobioapp.mitsubishi.JsonData.MPV;
import com.mobioapp.mitsubishi.JsonData.PICKUP;
import com.mobioapp.mitsubishi.JsonData.SUV;


public class TabCarsAdapter extends FragmentPagerAdapter{


	private String[] tabs = {" SEDAN ", " SUV ", " Pajero ", "   mpv "};

	public TabCarsAdapter(FragmentManager fm) {
		super(fm);
		// TODO Auto-generated constructor stub
	}

	@Override
	public CharSequence getPageTitle(int position) {
		return tabs[position];
	}

	@Override
	public Fragment getItem(int index) {
		switch (index) {
        case 0:
            // Top Rated fragment activity
        	return new Caller();

        case 1:
        	return new SUV();

        case 2:
        	return new MPV();

        case 3:
        	return new PICKUP();
        }
		return null;
	}

	@Override
	public int getCount() {
		// TODO Auto-generated method stub
		return tabs.length;
	}

}
