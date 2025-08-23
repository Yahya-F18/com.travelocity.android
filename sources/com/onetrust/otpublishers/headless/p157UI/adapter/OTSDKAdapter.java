package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.databinding.C19840e;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKListData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTSDKAdapter;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001,Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006-"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "sdkLevelOptOut", "alwaysActiveText", "alwaysActiveTextColor", "Lkotlin/Function2;", "", "", "onItemCheckedChange", "Lkotlin/Function1;", "isAlwaysActiveGroup", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "SDKViewHolder", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.r, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTSDKAdapter extends AbstractC4708n<SDKItem, a> {

    /* renamed from: d */
    @NotNull
    public final SDKListData f65677d;

    /* renamed from: e */
    public final OTConfiguration f65678e;

    /* renamed from: f */
    public final String f65679f;

    /* renamed from: g */
    public final String f65680g;

    /* renamed from: h */
    public final String f65681h;

    /* renamed from: i */
    @NotNull
    public final Function2<String, Boolean, Unit> f65682i;

    /* renamed from: j */
    @NotNull
    public final Function1<String, Boolean> f65683j;

    /* renamed from: k */
    public LayoutInflater f65684k;

    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0019\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "sdkLevelOptOut", "alwaysActiveText", "alwaysActiveTextColor", "Lkotlin/Function2;", "", "", "onItemCheckedChange", "Lkotlin/Function1;", "isAlwaysActiveGroup", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;Z)V", "configureDescription", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;)V", "configureName", "configureOTLogoProperty", "()V", "configureSdkToggleVisibility", "configureToggles", "isOn", "setToggleColor", "(Z)V", "Ljava/lang/String;", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.r$a */
    public static final class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        @NotNull
        public final C19840e f65685d;

        /* renamed from: e */
        @NotNull
        public final SDKListData f65686e;

        /* renamed from: f */
        public final OTConfiguration f65687f;

        /* renamed from: g */
        public final String f65688g;

        /* renamed from: h */
        public final String f65689h;

        /* renamed from: i */
        public final String f65690i;

        /* renamed from: j */
        @NotNull
        public final Function2<String, Boolean, Unit> f65691j;

        /* renamed from: k */
        @NotNull
        public final Function1<String, Boolean> f65692k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C19840e binding, @NotNull SDKListData sdkListData, OTConfiguration oTConfiguration, String str, String str2, String str3, @NotNull Function2<? super String, ? super Boolean, Unit> onItemCheckedChange, @NotNull Function1<? super String, Boolean> isAlwaysActiveGroup) {
            super(binding.m56107a());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(sdkListData, "sdkListData");
            Intrinsics.checkNotNullParameter(onItemCheckedChange, "onItemCheckedChange");
            Intrinsics.checkNotNullParameter(isAlwaysActiveGroup, "isAlwaysActiveGroup");
            this.f65685d = binding;
            this.f65686e = sdkListData;
            this.f65687f = oTConfiguration;
            this.f65688g = str;
            this.f65689h = str2;
            this.f65690i = str3;
            this.f65691j = onItemCheckedChange;
            this.f65692k = isAlwaysActiveGroup;
        }

        /* renamed from: b */
        public static final void m55765b(a this$0, SDKItem item, CompoundButton compoundButton, boolean z14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.f65691j.invoke(item.id, Boolean.valueOf(z14));
            SwitchCompat switchCompat = this$0.f65685d.f66413f;
            String str = z14 ? this$0.f65686e.toggleThumbColorOn : this$0.f65686e.toggleThumbColorOff;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "");
            C19573z.m55333s(switchCompat, this$0.f65686e.toggleTrackColor, str);
        }

        /* renamed from: a */
        public final void m55766a(final SDKItem sDKItem) {
            C19840e c19840e = this.f65685d;
            c19840e.f66413f.setOnCheckedChangeListener(null);
            c19840e.f66413f.setContentDescription(this.f65686e.consentLabel);
            c19840e.f66413f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.q
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                    OTSDKAdapter.a.m55765b(this.f65673a, sDKItem, compoundButton, z14);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OTSDKAdapter(@NotNull SDKListData sdkListData, OTConfiguration oTConfiguration, String str, String str2, String str3, @NotNull Function2<? super String, ? super Boolean, Unit> onItemCheckedChange, @NotNull Function1<? super String, Boolean> isAlwaysActiveGroup) {
        super(new OTSDKDiffCallBack());
        Intrinsics.checkNotNullParameter(sdkListData, "sdkListData");
        Intrinsics.checkNotNullParameter(onItemCheckedChange, "onItemCheckedChange");
        Intrinsics.checkNotNullParameter(isAlwaysActiveGroup, "isAlwaysActiveGroup");
        this.f65677d = sdkListData;
        this.f65678e = oTConfiguration;
        this.f65679f = str;
        this.f65680g = str2;
        this.f65681h = str3;
        this.f65682i = onItemCheckedChange;
        this.f65683j = isAlwaysActiveGroup;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int i14) throws Resources.NotFoundException {
        int i15;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        SwitchCompat switchButton;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SDKItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "currentList");
        SDKItem sDKItem = (SDKItem) CollectionsKt.m123365x0(currentList, i14);
        boolean z15 = i14 == getItemCount() - 1;
        C19840e c19840e = holder.f65685d;
        RelativeLayout itemLayout = c19840e.f66410c;
        Intrinsics.checkNotNullExpressionValue(itemLayout, "itemLayout");
        itemLayout.setVisibility(!z15 ? 0 : 8);
        TextView viewPoweredByLogo = c19840e.f66415h;
        Intrinsics.checkNotNullExpressionValue(viewPoweredByLogo, "viewPoweredByLogo");
        viewPoweredByLogo.setVisibility(z15 ? 0 : 8);
        String str3 = "";
        if (z15 || sDKItem == null) {
            TextView textView = holder.f65685d.f66415h;
            C19666x c19666x = holder.f65686e.otPCUIProperty;
            if (c19666x == null || !c19666x.f65408i) {
                Intrinsics.checkNotNullExpressionValue(textView, "");
                textView.setVisibility(8);
                return;
            }
            C19643c c19643c = c19666x.f65411l;
            Intrinsics.checkNotNullExpressionValue(c19643c, "sdkListData.otPCUIProper…leDescriptionTextProperty");
            textView.setTextColor(Color.parseColor(c19643c.f65262c));
            Intrinsics.checkNotNullExpressionValue(textView, "");
            C19721g.m55801i(textView, c19643c.f65260a.f65321b);
            C19655m c19655m = c19643c.f65260a;
            Intrinsics.checkNotNullExpressionValue(c19655m, "descriptionTextProperty.fontProperty");
            C19721g.m55796d(textView, c19655m, holder.f65687f);
            textView.setTextAlignment(C19573z.m55314G(textView.getContext()) ? 6 : 4);
            return;
        }
        TextView textView2 = holder.f65685d.f66412e;
        textView2.setText(sDKItem.name);
        C19643c c19643c2 = holder.f65686e.summaryTitle;
        OTConfiguration oTConfiguration = holder.f65687f;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        C19721g.m55794b(textView2, c19643c2, null, oTConfiguration, false, 2);
        TextView textView3 = holder.f65685d.f66411d;
        Intrinsics.checkNotNullExpressionValue(textView3, "");
        String str4 = sDKItem.description;
        if (str4 == null || str4.length() == 0 || !holder.f65686e.showSdkDescription || Intrinsics.m123810e("null", sDKItem.description)) {
            i15 = 8;
        } else {
            C19721g.m55799g(textView3, sDKItem.description);
            i15 = 0;
        }
        textView3.setVisibility(i15);
        C19721g.m55794b(textView3, holder.f65686e.summaryDescription, null, holder.f65687f, false, 2);
        holder.m55766a(sDKItem);
        c19840e.f66412e.setLabelFor(C19617R.id.switchButton);
        View view3 = c19840e.f66414g;
        Intrinsics.checkNotNullExpressionValue(view3, "view3");
        C19573z.m55326l(view3, holder.f65686e.dividerColor);
        SwitchCompat switchButton2 = c19840e.f66413f;
        Intrinsics.checkNotNullExpressionValue(switchButton2, "switchButton");
        switchButton2.setVisibility(0);
        if (!Boolean.parseBoolean(holder.f65688g)) {
            SwitchCompat switchButton3 = c19840e.f66413f;
            Intrinsics.checkNotNullExpressionValue(switchButton3, "switchButton");
            switchButton3.setVisibility(8);
            TextView alwaysActiveTextSdk = c19840e.f66409b;
            Intrinsics.checkNotNullExpressionValue(alwaysActiveTextSdk, "alwaysActiveTextSdk");
            alwaysActiveTextSdk.setVisibility(8);
            return;
        }
        C19840e c19840e2 = holder.f65685d;
        Context context = c19840e2.f66408a.getContext();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new SharedPreferencesC19595f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        String str5 = sDKItem.id;
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str5)) {
                    str3 = next;
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e14.getMessage());
        }
        if (str3 == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(str3, "SdkListHelper(root.conte…d(item.id) ?: return@with");
        if (holder.f65692k.invoke(str3).booleanValue()) {
            SwitchCompat switchButton4 = c19840e2.f66413f;
            Intrinsics.checkNotNullExpressionValue(switchButton4, "switchButton");
            switchButton4.setVisibility(8);
            TextView alwaysActiveTextSdk2 = c19840e2.f66409b;
            Intrinsics.checkNotNullExpressionValue(alwaysActiveTextSdk2, "alwaysActiveTextSdk");
            alwaysActiveTextSdk2.setVisibility(0);
            c19840e2.f66409b.setText(holder.f65689h);
            C19643c c19643c3 = holder.f65686e.summaryTitle;
            TextView alwaysActiveTextSdk3 = c19840e2.f66409b;
            OTConfiguration oTConfiguration2 = holder.f65687f;
            Intrinsics.checkNotNullExpressionValue(alwaysActiveTextSdk3, "alwaysActiveTextSdk");
            C19721g.m55794b(alwaysActiveTextSdk3, c19643c3, null, oTConfiguration2, false, 2);
            String str6 = holder.f65690i;
            if (str6 == null || str6.length() == 0) {
                return;
            }
            c19840e2.f66409b.setTextColor(Color.parseColor(holder.f65690i));
            return;
        }
        TextView alwaysActiveTextSdk4 = c19840e2.f66409b;
        Intrinsics.checkNotNullExpressionValue(alwaysActiveTextSdk4, "alwaysActiveTextSdk");
        alwaysActiveTextSdk4.setVisibility(8);
        int iOrdinal = sDKItem.consentState.ordinal();
        if (iOrdinal == 0) {
            c19840e2.f66413f.setChecked(true);
            switchButton = c19840e2.f66413f;
            Intrinsics.checkNotNullExpressionValue(switchButton, "switchButton");
            SDKListData sDKListData = holder.f65686e;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOn;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                SwitchCompat switchButton5 = c19840e2.f66413f;
                Intrinsics.checkNotNullExpressionValue(switchButton5, "switchButton");
                switchButton5.setVisibility(8);
                return;
            }
            c19840e2.f66413f.setChecked(false);
            switchButton = c19840e2.f66413f;
            Intrinsics.checkNotNullExpressionValue(switchButton, "switchButton");
            SDKListData sDKListData2 = holder.f65686e;
            str = sDKListData2.toggleTrackColor;
            str2 = sDKListData2.toggleThumbColorOff;
        }
        C19573z.m55333s(switchButton, str, str2);
    }

    @Override // androidx.recyclerview.widget.AbstractC4708n, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return getCurrentList().size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(recyclerView.context)");
        this.f65684k = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup parent, int i14) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflater = this.f65684k;
        if (layoutInflater == null) {
            Intrinsics.m123828w("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(C19617R.layout.ot_sdk_list_item, parent, false);
        int i15 = C19617R.id.alwaysActiveTextSdk;
        TextView textView = (TextView) viewInflate.findViewById(i15);
        if (textView != null) {
            i15 = C19617R.id.item_layout;
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i15);
            if (relativeLayout != null) {
                i15 = C19617R.id.sdk_description;
                TextView textView2 = (TextView) viewInflate.findViewById(i15);
                if (textView2 != null) {
                    FrameLayout frameLayout = (FrameLayout) viewInflate;
                    i15 = C19617R.id.sdk_name;
                    TextView textView3 = (TextView) viewInflate.findViewById(i15);
                    if (textView3 != null) {
                        i15 = C19617R.id.switchButton;
                        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i15);
                        if (switchCompat != null && (viewFindViewById = viewInflate.findViewById((i15 = C19617R.id.view3))) != null) {
                            i15 = C19617R.id.view_powered_by_logo;
                            TextView textView4 = (TextView) viewInflate.findViewById(i15);
                            if (textView4 != null) {
                                C19840e c19840e = new C19840e(frameLayout, textView, relativeLayout, textView2, frameLayout, textView3, switchCompat, viewFindViewById, textView4);
                                Intrinsics.checkNotNullExpressionValue(c19840e, "inflate(inflater, parent, false)");
                                return new a(c19840e, this.f65677d, this.f65678e, this.f65679f, this.f65680g, this.f65681h, this.f65682i, this.f65683j);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i15)));
    }
}
