package com.example.day_after_day.ui.Music;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.day_after_day.R;
import com.example.day_after_day.databinding.FragmentCustomBinding;
import com.example.day_after_day.ui.ViewModel.TimeViewModel;


public class CustomFragment extends Fragment {
    private FragmentCustomBinding binding;
    private TimeViewModel timeViewModel;
    public CustomFragment() {
        // Required empty public constructor
    }


    public static CustomFragment newInstance(String param1) {
        CustomFragment fragment = new CustomFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCustomBinding.inflate(inflater);
        timeViewModel = new ViewModelProvider(requireActivity()).get(TimeViewModel.class);
        binding.view.setRotationSpeed(timeViewModel.getTime().getValue());
        binding.view.setviewModel(timeViewModel);
        binding.view.setLifecycleOwner(requireActivity());
        timeViewModel.getProgress().observe(requireActivity(), new Observer<Float>() {
            @Override
            public void onChanged(Float aFloat) {
                if(aFloat!=null){
                    String formatted = String.format("%.1f",aFloat);
                    binding.progress.setText(formatted);
                }
            }
        });
        timeViewModel.getDrawcurrent().observe(requireActivity(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer integer) {
                float time = integer/60000f;
                String time2 = String.format("%.1f",time);
                    binding.currenttime.setText(time2);
            }
        });
        Float toatltime = (float) (timeViewModel.getTime().getValue()/60000f);
        String t = String.format("%.1f",toatltime);
        binding.currenttimeTotal.setText(t);

        timeViewModel.getTotal().observe(requireActivity(), new Observer<Float>() {
            @Override
            public void onChanged(Float aFloat) {
                float timeok = aFloat/60000f;
                String time = String.format("%.1f",timeok);
                binding.totaltime.setText(time);
            }
        });

       // Log.d("Main3","时间为"+timeViewModel.getTime());
        return binding.getRoot();
    }
}