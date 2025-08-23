package com.expedia.bookings.androidcommon.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.fragments.helpers.HeadingHelper;
import com.expedia.bookings.androidcommon.json.JSONUtils;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.json.JSONable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AboutSectionFragment extends Fragment {
    protected static final String ARG_ROW_DESCRIPTORS = "ARG_ROW_DESCRIPTORS";
    protected static final String ARG_THEME = "THEME_MODE";
    protected static final String ARG_TITLE = "ARG_TITLE";
    protected static final int ROW_DARK_MODE = 21;
    protected static final String TALKBACK_BREAK = ". ";
    protected LinearLayout sectionLayout;

    public interface AboutSectionFragmentListener {
        boolean onAboutRowClicked(int i14);
    }

    public static class Builder {
        protected Context mContext;
        protected Bundle mArgs = new Bundle();
        protected ArrayList<RowDescriptor> mRowDescriptors = new ArrayList<>();

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder addRow(int i14, int i15) {
            addRow(this.mContext.getString(i14), i15);
            return this;
        }

        public Builder addTwoLineRow(int i14, int i15, int i16, String str) {
            RowDescriptor rowDescriptor = new RowDescriptor();
            rowDescriptor.title = this.mContext.getString(i15);
            rowDescriptor.description = this.mContext.getString(i16);
            rowDescriptor.clickTag = i14;
            rowDescriptor.contentDescription = rowDescriptor.title + AboutSectionFragment.TALKBACK_BREAK + str;
            addRow(rowDescriptor);
            return this;
        }

        public AboutSectionFragment build() {
            JSONUtils.putJSONableList(this.mArgs, AboutSectionFragment.ARG_ROW_DESCRIPTORS, this.mRowDescriptors);
            AboutSectionFragment aboutSectionFragmentNewInstance = AboutSectionFragment.newInstance();
            aboutSectionFragmentNewInstance.setArguments(this.mArgs);
            return aboutSectionFragmentNewInstance;
        }

        public int getRowSize() {
            return this.mRowDescriptors.size();
        }

        public Builder setTitle(int i14) {
            setTitle(this.mContext.getString(i14));
            return this;
        }

        public Builder addRow(String str, int i14) {
            RowDescriptor rowDescriptor = new RowDescriptor();
            rowDescriptor.title = str;
            rowDescriptor.clickTag = i14;
            addRow(rowDescriptor);
            return this;
        }

        public Builder setTitle(String str) {
            this.mArgs.putString(AboutSectionFragment.ARG_TITLE, str);
            return this;
        }

        public Builder addRow(int i14, int i15, String str) {
            RowDescriptor rowDescriptor = new RowDescriptor();
            rowDescriptor.title = this.mContext.getString(i15);
            rowDescriptor.clickTag = i14;
            rowDescriptor.contentDescription = str;
            addRow(rowDescriptor);
            return this;
        }

        public Builder addRow(int i14, String str, String str2) {
            RowDescriptor rowDescriptor = new RowDescriptor();
            rowDescriptor.title = str;
            rowDescriptor.clickTag = i14;
            rowDescriptor.contentDescription = str2;
            addRow(rowDescriptor);
            return this;
        }

        public Builder addRow(RowDescriptor rowDescriptor) {
            this.mRowDescriptors.add(rowDescriptor);
            return this;
        }
    }

    public static class RowDescriptor implements JSONable {
        public static final int UNKNOWN_ID = 0;
        public int clickTag = 0;
        public String contentDescription;
        public String description;
        public String title;

        @Override // com.expedia.bookings.platformfeatures.json.JSONable
        public boolean fromJson(JSONObject jSONObject) {
            this.title = jSONObject.optString("title", null);
            this.description = jSONObject.optString("description", null);
            this.contentDescription = jSONObject.optString("contentDescription", null);
            this.clickTag = jSONObject.optInt("clickTag", 0);
            return true;
        }

        public boolean isComplex() {
            return !TextUtils.isEmpty(this.description);
        }

        @Override // com.expedia.bookings.platformfeatures.json.JSONable
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(this.title)) {
                    jSONObject.put("title", this.title);
                }
                if (!TextUtils.isEmpty(this.description)) {
                    jSONObject.put("description", this.description);
                }
                if (!TextUtils.isEmpty(this.contentDescription)) {
                    jSONObject.put("contentDescription", this.contentDescription);
                }
                jSONObject.put("clickTag", this.clickTag);
                return jSONObject;
            } catch (JSONException e14) {
                Log.m40571w("Could not write RowDescriptor JSON", e14);
                return jSONObject;
            }
        }
    }

    public static AboutSectionFragment newInstance() {
        return new AboutSectionFragment();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof AboutSectionFragmentListener)) {
            throw new RuntimeException("Activity must implement AboutSectionFragmentListener to use this fragment");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C10001R.layout.fragment_about_section, viewGroup, false);
        Bundle arguments = getArguments();
        TextView textView = (TextView) C10637Ui.findView(viewGroup2, C10001R.id.section_title);
        this.sectionLayout = (LinearLayout) C10637Ui.findView(viewGroup2, C10001R.id.section_layout);
        HeadingHelper.INSTANCE.setHeadingAndAccessibility(arguments.getString(ARG_TITLE), textView);
        List jSONableList = JSONUtils.getJSONableList(arguments, ARG_ROW_DESCRIPTORS, RowDescriptor.class);
        for (int i14 = 0; i14 < jSONableList.size(); i14++) {
            RowDescriptor rowDescriptor = (RowDescriptor) jSONableList.get(i14);
            View viewInflate = rowDescriptor.isComplex() ? layoutInflater.inflate(C10001R.layout.snippet_about_row_complex, (ViewGroup) this.sectionLayout, false) : layoutInflater.inflate(C10001R.layout.snippet_about_row_simple, (ViewGroup) this.sectionLayout, false);
            String str = rowDescriptor.contentDescription;
            if (str != null) {
                viewInflate.setContentDescription(str);
            }
            viewInflate.setTag(Integer.valueOf(rowDescriptor.clickTag));
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.fragments.AboutSectionFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (view.getTag() == null) {
                        Log.m40568w("No id set for AboutSectionFragment row");
                        return;
                    }
                    int iIntValue = ((Integer) view.getTag()).intValue();
                    if (AboutSectionFragment.this.getActivity() != null) {
                        ((AboutSectionFragmentListener) AboutSectionFragment.this.getActivity()).onAboutRowClicked(iIntValue);
                    }
                }
            });
            TextView textView2 = (TextView) C10637Ui.findView(viewInflate, C10001R.id.row_title);
            if (TextUtils.isEmpty(rowDescriptor.title)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(rowDescriptor.title);
            }
            if (rowDescriptor.isComplex()) {
                TextView textView3 = (TextView) C10637Ui.findView(viewInflate, C10001R.id.row_description);
                if (TextUtils.isEmpty(rowDescriptor.description)) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(rowDescriptor.description);
                }
            }
            if (i14 > 0) {
                this.sectionLayout.addView(layoutInflater.inflate(C10001R.layout.snippet_about_divider, (ViewGroup) this.sectionLayout, false));
            }
            this.sectionLayout.addView(viewInflate);
        }
        return viewGroup2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_THEME)) {
            return;
        }
        updateRowDescription(21, arguments.getString(ARG_THEME));
    }

    public void setRowVisibility(int i14, int i15) {
        View viewFindViewWithTag;
        View view = getView();
        if (view == null || (viewFindViewWithTag = view.findViewWithTag(Integer.valueOf(i14))) == null) {
            return;
        }
        viewFindViewWithTag.setVisibility(i15);
        ViewGroup viewGroup = (ViewGroup) viewFindViewWithTag.getParent();
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (viewGroup.getChildAt(i16) == viewFindViewWithTag) {
                if (i16 > 0) {
                    viewGroup.getChildAt(i16 - 1).setVisibility(i15);
                    return;
                }
                return;
            }
        }
    }

    public void updateRowDescription(int i14, String str) {
        View viewFindViewWithTag;
        View view = getView();
        if (view == null || (viewFindViewWithTag = view.findViewWithTag(Integer.valueOf(i14))) == null) {
            return;
        }
        ((TextView) viewFindViewWithTag.findViewById(C10001R.id.row_description)).setText(str);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString(ARG_THEME, str);
        }
    }
}
