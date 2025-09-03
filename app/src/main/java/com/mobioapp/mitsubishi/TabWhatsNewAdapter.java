package com.mobioapp.mitsubishi;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;

import com.mobioapp.mitsubishi.utility.WhatsNewNotice;
import com.mobioapp.mitsubishi.utility.WhatsNewOffers;

/**
 * Created by rohan on 1/27/16.
 */
public class TabWhatsNewAdapter extends FragmentPagerAdapter {

    private String[] tabs = {"NOTICE", "CURRENT OFFERS"};


    public TabWhatsNewAdapter(FragmentManager fm) {
        super(fm);
        // TODO Auto-generated constructor stub
    }

    @Override
    public CharSequence getPageTitle(int position) {

        return tabs[position];
    }

    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                // Top Rated fragment activity
                return new WhatsNewNotice();
            case 1:

                return new WhatsNewOffers();


        }
        return null;
    }

    @Override
    public int getCount() {
        return tabs.length;
    }
}
