package com.datacom.mmpc;
import java.util.List;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class AppInfoAdapter extends BaseAdapter {
	private Context mContext;
	private List<AppInfo> mListAppInfo;	

	public AppInfoAdapter(Context context, List<AppInfo> list) {
		mContext = context;
		mListAppInfo = list;
	}

	@Override
	public int getCount() {
		return mListAppInfo.size();
	}

	@Override
	public Object getItem(int position) {
		return mListAppInfo.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		AppInfo entry = mListAppInfo.get(position);
		ViewHolder holder = null;

		if(convertView == null) {
			LayoutInflater inflater = LayoutInflater.from(mContext);
			convertView = inflater.inflate(R.layout.layout_appinfo, null);
			holder = new ViewHolder();
			holder.ivIcon = (ImageView)convertView.findViewById(R.id.ivIcon);
			holder.tvName = (TextView)convertView.findViewById(R.id.tvName);			
			convertView.setTag(holder);
		}
		else {
			holder = (ViewHolder)convertView.getTag();
		}

		holder.ivIcon.setImageBitmap(entry.getIcon());
		holder.tvName.setText(entry.getName());
		
		

		return convertView;
	}

	static class ViewHolder {
		ImageView ivIcon;
		TextView tvName;
	}
}
