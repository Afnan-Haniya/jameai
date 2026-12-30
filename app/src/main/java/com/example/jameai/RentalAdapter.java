package com.example.jameai;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jameai.databinding.ItemRentalBinding;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class RentalAdapter extends ListAdapter<Rental, RentalAdapter.RentalViewHolder> {

    public RentalAdapter() {
        super(new RentalDiff());
    }

    @NonNull
    @Override
    public RentalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRentalBinding binding = ItemRentalBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new RentalViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RentalViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class RentalViewHolder extends RecyclerView.ViewHolder {

        private final ItemRentalBinding binding;
        private final SimpleDateFormat dateFormat = new SimpleDateFormat("d MMM yyyy", Locale.US);

        RentalViewHolder(ItemRentalBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Rental rental) {
            binding.tvToolTitle.setText(rental.getToolTitle());
            binding.tvStatus.setText(rental.getStatus());
            if (rental.getReturnDate() != null) {
                binding.tvReturnDate.setText("Return by " + dateFormat.format(rental.getReturnDate()));
            } else {
                binding.tvReturnDate.setText("");
            }
        }
    }

    static class RentalDiff extends DiffUtil.ItemCallback<Rental> {

        @Override
        public boolean areItemsTheSame(@NonNull Rental oldRental, @NonNull Rental newRental) {
            return oldRental.getId() == newRental.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Rental oldRental, @NonNull Rental newRental) {
            return oldRental.getStatus().equals(newRental.getStatus());
        }
    }
}