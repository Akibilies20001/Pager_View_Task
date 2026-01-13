package com.example.pagerviewtask;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class FragmentPagerViewAdapter extends FragmentStateAdapter {


    List<Fragment> fragments = new ArrayList<Fragment>();



    List<String> fragmentName = new ArrayList<String>();


    public String getFragmentName(int pos) {
        return fragmentName.get(pos);
    }

    public FragmentPagerViewAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public void addFragment(Fragment fragment, String str) {
        this.fragments.add(fragment);
        this.fragmentName.add(str);
    }



    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size();
    }
}
