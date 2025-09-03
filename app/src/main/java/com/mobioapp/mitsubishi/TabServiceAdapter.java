package com.mobioapp.mitsubishi;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;

import com.mobioapp.mitsubishi.utility.GeneralQuery;

public class TabServiceAdapter extends FragmentPagerAdapter {


    private String[] tabs = {"SERVICE REQUEST", "GENERAL QUERY", "SHOWROOM LOCATION"};

    public TabServiceAdapter(FragmentManager fm) {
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
                return new FeedBack();
            case 1:

                return new GeneralQuery();

            case 2:
                return new MapViewShow();

        }
        return null;
    }

    @Override
    public int getCount() {
        // TODO Auto-generated method stub
        return tabs.length;
    }

}
