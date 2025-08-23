package com.expedia.bookings.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.fragments.AboutSectionFragment;
import com.expedia.bookings.androidcommon.json.JSONUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AboutSectionWithCustomLayoutFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0003\u001a\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J3\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u00142!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\r0\u0016¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment;", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "addCustomViewToParentLayout", "", "customLayoutAndIndexWereSet", "", "rowDescriptorWithCustomLayout", "Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment$RowDescriptorWithCustomLayout;", "setupCustomViewIfAdded", "viewId", "", "setupFunction", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "Companion", "Builder", "RowDescriptorWithCustomLayout", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AboutSectionWithCustomLayoutFragment extends AboutSectionFragment {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AboutSectionWithCustomLayoutFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment$Builder;", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment$Builder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "addCustomViewRow", RowDescriptorWithCustomLayout.ROW_LAYOUT_RES_ID_NAME, "", "layoutIndexToAddViewAt", "rowTag", "build", "Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder extends AboutSectionFragment.Builder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @NotNull
        public final Builder addCustomViewRow(int layoutResId, int layoutIndexToAddViewAt, int rowTag) {
            RowDescriptorWithCustomLayout rowDescriptorWithCustomLayout = new RowDescriptorWithCustomLayout();
            rowDescriptorWithCustomLayout.setLayoutResId(layoutResId);
            rowDescriptorWithCustomLayout.setLayoutIndexToAddViewAt(layoutIndexToAddViewAt);
            rowDescriptorWithCustomLayout.clickTag = rowTag;
            addRow(rowDescriptorWithCustomLayout);
            return this;
        }

        @Override // com.expedia.bookings.androidcommon.fragments.AboutSectionFragment.Builder
        @NotNull
        public AboutSectionWithCustomLayoutFragment build() {
            JSONUtils.putJSONableList(this.mArgs, "ARG_ROW_DESCRIPTORS", this.mRowDescriptors);
            AboutSectionWithCustomLayoutFragment aboutSectionWithCustomLayoutFragmentNewInstance = AboutSectionWithCustomLayoutFragment.INSTANCE.newInstance();
            aboutSectionWithCustomLayoutFragmentNewInstance.setArguments(this.mArgs);
            return aboutSectionWithCustomLayoutFragmentNewInstance;
        }
    }

    /* compiled from: AboutSectionWithCustomLayoutFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AboutSectionWithCustomLayoutFragment newInstance() {
            return new AboutSectionWithCustomLayoutFragment();
        }

        private Companion() {
        }
    }

    /* compiled from: AboutSectionWithCustomLayoutFragment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/fragment/AboutSectionWithCustomLayoutFragment$RowDescriptorWithCustomLayout;", "Lcom/expedia/bookings/androidcommon/fragments/AboutSectionFragment$RowDescriptor;", "<init>", "()V", RowDescriptorWithCustomLayout.ROW_LAYOUT_RES_ID_NAME, "", "getLayoutResId", "()I", "setLayoutResId", "(I)V", "layoutIndexToAddViewAt", "getLayoutIndexToAddViewAt", "setLayoutIndexToAddViewAt", "toJson", "Lorg/json/JSONObject;", "fromJson", "", "obj", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RowDescriptorWithCustomLayout extends AboutSectionFragment.RowDescriptor {
        public static final int NOT_ADDED = -1;

        @NotNull
        public static final String ROW_LAYOUT_INDEX_TO_ADD_VIEW_AT_NAME = "rowLayouIndexToAddViewAt";

        @NotNull
        public static final String ROW_LAYOUT_RES_ID_NAME = "layoutResId";
        public static final int $stable = 8;
        private int layoutResId = -1;
        private int layoutIndexToAddViewAt = -1;

        @Override // com.expedia.bookings.androidcommon.fragments.AboutSectionFragment.RowDescriptor, com.expedia.bookings.platformfeatures.json.JSONable
        public boolean fromJson(@NotNull JSONObject obj) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            this.layoutResId = obj.optInt(ROW_LAYOUT_RES_ID_NAME, -1);
            this.layoutIndexToAddViewAt = obj.optInt(ROW_LAYOUT_INDEX_TO_ADD_VIEW_AT_NAME, -1);
            return super.fromJson(obj);
        }

        public final int getLayoutIndexToAddViewAt() {
            return this.layoutIndexToAddViewAt;
        }

        public final int getLayoutResId() {
            return this.layoutResId;
        }

        public final void setLayoutIndexToAddViewAt(int i14) {
            this.layoutIndexToAddViewAt = i14;
        }

        public final void setLayoutResId(int i14) {
            this.layoutResId = i14;
        }

        @Override // com.expedia.bookings.androidcommon.fragments.AboutSectionFragment.RowDescriptor, com.expedia.bookings.platformfeatures.json.JSONable
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject json = super.toJson();
            try {
                int i14 = this.layoutResId;
                if (i14 != -1 && this.layoutIndexToAddViewAt != -1) {
                    json.put(ROW_LAYOUT_RES_ID_NAME, i14);
                    json.put(ROW_LAYOUT_INDEX_TO_ADD_VIEW_AT_NAME, this.layoutIndexToAddViewAt);
                }
            } catch (JSONException e14) {
                Log.m40571w("Could not write RowDescriptor JSON", e14);
            }
            Intrinsics.m123812g(json);
            return json;
        }
    }

    private final void addCustomViewToParentLayout(LayoutInflater inflater) {
        List<RowDescriptorWithCustomLayout> jSONableList = JSONUtils.getJSONableList(getArguments(), "ARG_ROW_DESCRIPTORS", RowDescriptorWithCustomLayout.class);
        if (jSONableList != null) {
            for (RowDescriptorWithCustomLayout rowDescriptorWithCustomLayout : jSONableList) {
                Intrinsics.m123812g(rowDescriptorWithCustomLayout);
                if (customLayoutAndIndexWereSet(rowDescriptorWithCustomLayout)) {
                    View viewInflate = inflater.inflate(rowDescriptorWithCustomLayout.getLayoutResId(), (ViewGroup) this.sectionLayout, false);
                    viewInflate.setTag(Integer.valueOf(rowDescriptorWithCustomLayout.clickTag));
                    this.sectionLayout.addView(viewInflate, rowDescriptorWithCustomLayout.getLayoutIndexToAddViewAt());
                }
            }
        }
    }

    private final boolean customLayoutAndIndexWereSet(RowDescriptorWithCustomLayout rowDescriptorWithCustomLayout) {
        return (rowDescriptorWithCustomLayout.getLayoutResId() == -1 || rowDescriptorWithCustomLayout.getLayoutIndexToAddViewAt() == -1) ? false : true;
    }

    @JvmStatic
    @NotNull
    public static final AboutSectionWithCustomLayoutFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // com.expedia.bookings.androidcommon.fragments.AboutSectionFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        addCustomViewToParentLayout(inflater);
        return viewOnCreateView;
    }

    public final void setupCustomViewIfAdded(int viewId, @NotNull Function1<? super View, Unit> setupFunction) {
        Intrinsics.checkNotNullParameter(setupFunction, "setupFunction");
        LinearLayout linearLayout = this.sectionLayout;
        View viewFindViewById = linearLayout != null ? linearLayout.findViewById(viewId) : null;
        if (viewFindViewById != null) {
            setupFunction.invoke(viewFindViewById);
        }
    }
}
