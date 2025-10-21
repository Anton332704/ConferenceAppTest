package com.example.feature_calendar.presentaion.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.feature_calendar.databinding.ItemConferenceBinding
import com.example.feature_calendar.databinding.ItemDateBinding
import com.example.feature_calendar.presentaion.model.ConferenceUI

class ConferenceAdapter(
    private val onClick: (ConferenceUI) -> Unit
): ListAdapter<ConferenceListItem, RecyclerView.ViewHolder>(DiffCallback) {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_CONFERENCE = 1
    }

    inner class HeaderViewHolder(private val binding: ItemDateBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(header: ConferenceListItem.Header) {
            binding.textMonth.text = header.month
        }
    }

    inner class ConferenceViewHolder(private val binding: ItemConferenceBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ConferenceListItem.ConferenceCard) = with(binding) {
            textView.text = item.conference.name
            dateFirst.text = item.conference.startDay
            dateSecond.text = item.conference.endDay
            monthStart.text = item.conference.startMonthShort
            monthEnd.text = item.conference.endMonthShort
            place.text = item.conference.place
            Glide.with(imageLeft)
                .load(item.conference.imgConference)
                .centerCrop()
                .into(imageLeft)
            val categoriesAdapter = CategoriesAdapter(item.conference.category)
            rvCategories.apply {
                layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
                adapter = categoriesAdapter
            }
            root.setOnClickListener {
                onClick(item.conference) // вызываем callback при клике
            }
        }
    }


    override fun getItemViewType(position: Int): Int = when (getItem(position)) {
        is ConferenceListItem.Header -> TYPE_HEADER
        is ConferenceListItem.ConferenceCard -> TYPE_CONFERENCE
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER -> {
                val binding = ItemDateBinding.inflate(inflater, parent, false)
                HeaderViewHolder(binding)
            }
            TYPE_CONFERENCE -> {
                val binding = ItemConferenceBinding.inflate(inflater, parent, false)
                ConferenceViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Unknown viewType: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is ConferenceListItem.Header -> (holder as HeaderViewHolder).bind(item)
            is ConferenceListItem.ConferenceCard -> (holder as ConferenceViewHolder).bind(item)
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<ConferenceListItem>() {
        override fun areItemsTheSame(oldItem: ConferenceListItem, newItem: ConferenceListItem): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: ConferenceListItem, newItem: ConferenceListItem): Boolean =
            oldItem == newItem
    }
}