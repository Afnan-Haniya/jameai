package com.example.jameai;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jameai.databinding.ItemToolBinding;

public class ToolAdapter extends ListAdapter<Tool, ToolAdapter.ToolViewHolder> {
    public ToolAdapter() {
        super(new ToolDiff());
    }

    @NonNull
    @Override
    public ToolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemToolBinding binding = ItemToolBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ToolViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ToolViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class ToolViewHolder extends RecyclerView.ViewHolder {

        private final ItemToolBinding binding;

        ToolViewHolder(ItemToolBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Tool tool) {
            binding.tvTitle.setText(tool.getTitle());
            binding.tvUniversity.setText(tool.getUniversityName());
            binding.tvPrice.setText(PriceFormatter.formatRates(tool.getDailyPrice(), tool.getSemesterPrice()));
            binding.tvDetails.setText(tool.getCategory() + " · " + tool.getCondition());

            if ("Textbooks".equals(tool.getCategory())) {
                binding.ivTool.setImageResource(R.drawable.ic_book);
            } else {
                binding.ivTool.setImageResource(R.drawable.ic_tool);
            }

            if (!tool.isAvailable()) {
                binding.tvBadge.setText("Rented");
                binding.tvBadge.setVisibility(View.VISIBLE);
            } else if (tool.isFeatured()) {
                binding.tvBadge.setText("Featured");
                binding.tvBadge.setVisibility(View.VISIBLE);
            } else {
                binding.tvBadge.setVisibility(View.GONE);
            }
        }
    }

    static class ToolDiff extends DiffUtil.ItemCallback<Tool> {

        @Override
        public boolean areItemsTheSame(@NonNull Tool oldTool, @NonNull Tool newTool) {
            return oldTool.getId() == newTool.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Tool oldTool, @NonNull Tool newTool) {
            return oldTool.getTitle().equals(newTool.getTitle())
                    && oldTool.getDailyPrice() == newTool.getDailyPrice()
                    && oldTool.getSemesterPrice() == newTool.getSemesterPrice()
                    && oldTool.isAvailable() == newTool.isAvailable()
                    && oldTool.isFeatured() == newTool.isFeatured();
        }
    }
}
