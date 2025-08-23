package com.onetrust.otpublishers.headless.p157UI.adapter;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.databinding.C19842g;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorListData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTVendorAdapter;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001,Bt\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R/\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(RD\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006-"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "", "isChecked", "", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.i0, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTVendorAdapter extends AbstractC4708n<VendorItem, a> {

    /* renamed from: d */
    @NotNull
    public final VendorListData f65535d;

    /* renamed from: e */
    public final OTConfiguration f65536e;

    /* renamed from: f */
    @NotNull
    public final Function2<String, Boolean, Unit> f65537f;

    /* renamed from: g */
    @NotNull
    public final Function1<String, Unit> f65538g;

    /* renamed from: h */
    public LayoutInflater f65539h;

    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B|\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R/\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#RD\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006'"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "", "isChecked", "", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Z)V", "configureColors", "()V", "configurePoweredByLogo", "configureSwitchToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)V", "isOn", "setToggleColor", "(Z)V", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.i0$a */
    public static final class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        @NotNull
        public final C19842g f65540d;

        /* renamed from: e */
        @NotNull
        public final VendorListData f65541e;

        /* renamed from: f */
        public final OTConfiguration f65542f;

        /* renamed from: g */
        @NotNull
        public final Function2<String, Boolean, Unit> f65543g;

        /* renamed from: h */
        @NotNull
        public final Function1<String, Unit> f65544h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C19842g binding, @NotNull VendorListData vendorListData, OTConfiguration oTConfiguration, @NotNull Function2<? super String, ? super Boolean, Unit> onItemToggleCheckedChange, @NotNull Function1<? super String, Unit> onItemClicked) {
            super(binding.m56108a());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(vendorListData, "vendorListData");
            Intrinsics.checkNotNullParameter(onItemToggleCheckedChange, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
            this.f65540d = binding;
            this.f65541e = vendorListData;
            this.f65542f = oTConfiguration;
            this.f65543g = onItemToggleCheckedChange;
            this.f65544h = onItemClicked;
        }

        /* renamed from: c */
        public static final void m55701c(a this$0, VendorItem vendorItem, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.f65544h.invoke(vendorItem.id);
        }

        /* renamed from: d */
        public static final void m55702d(a this$0, VendorItem item, CompoundButton compoundButton, boolean z14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.f65543g.invoke(item.id, Boolean.valueOf(z14));
            this$0.m55705e(z14);
        }

        /* renamed from: a */
        public final void m55703a(final VendorItem vendorItem) throws Resources.NotFoundException {
            SwitchCompat switchCompat = this.f65540d.f66429d;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = vendorItem.consentState.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                m55705e(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                m55705e(false);
            } else if (iOrdinal == 2) {
                Intrinsics.checkNotNullExpressionValue(switchCompat, "");
                switchCompat.setVisibility(8);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.h0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                    OTVendorAdapter.a.m55702d(this.f65530a, vendorItem, compoundButton, z14);
                }
            });
            switchCompat.setContentDescription(this.f65541e.consentLabel);
        }

        /* renamed from: b */
        public final void m55704b(final VendorItem vendorItem, boolean z14) throws Resources.NotFoundException {
            C19842g c19842g = this.f65540d;
            RelativeLayout vlItems = c19842g.f66433h;
            Intrinsics.checkNotNullExpressionValue(vlItems, "vlItems");
            vlItems.setVisibility(!z14 ? 0 : 8);
            View view3 = c19842g.f66431f;
            Intrinsics.checkNotNullExpressionValue(view3, "view3");
            view3.setVisibility(!z14 ? 0 : 8);
            SwitchCompat switchButton = c19842g.f66429d;
            Intrinsics.checkNotNullExpressionValue(switchButton, "switchButton");
            switchButton.setVisibility(!z14 ? 0 : 8);
            SwitchCompat legitIntSwitchButton = c19842g.f66427b;
            Intrinsics.checkNotNullExpressionValue(legitIntSwitchButton, "legitIntSwitchButton");
            legitIntSwitchButton.setVisibility(!z14 ? 0 : 8);
            TextView viewPoweredByLogo = c19842g.f66432g;
            Intrinsics.checkNotNullExpressionValue(viewPoweredByLogo, "viewPoweredByLogo");
            viewPoweredByLogo.setVisibility(z14 ? 0 : 8);
            if (z14 || vendorItem == null) {
                TextView textView = this.f65540d.f66432g;
                C19666x c19666x = this.f65541e.otPCUIProperty;
                if (c19666x == null || !c19666x.f65408i) {
                    Intrinsics.checkNotNullExpressionValue(textView, "");
                    textView.setVisibility(8);
                    return;
                }
                C19643c c19643c = c19666x.f65411l;
                Intrinsics.checkNotNullExpressionValue(c19643c, "vendorListData.otPCUIPro…leDescriptionTextProperty");
                textView.setTextColor(Color.parseColor(c19643c.f65262c));
                Intrinsics.checkNotNullExpressionValue(textView, "");
                C19721g.m55801i(textView, c19643c.f65260a.f65321b);
                C19655m c19655m = c19643c.f65260a;
                Intrinsics.checkNotNullExpressionValue(c19655m, "descriptionTextProperty.fontProperty");
                C19721g.m55796d(textView, c19655m, this.f65542f);
                textView.setTextAlignment(C19573z.m55314G(textView.getContext()) ? 6 : 4);
                return;
            }
            c19842g.f66430e.setText(vendorItem.name);
            c19842g.f66430e.setLabelFor(C19617R.id.switchButton);
            SwitchCompat legitIntSwitchButton2 = c19842g.f66427b;
            Intrinsics.checkNotNullExpressionValue(legitIntSwitchButton2, "legitIntSwitchButton");
            legitIntSwitchButton2.setVisibility(8);
            c19842g.f66433h.setOnClickListener(null);
            c19842g.f66433h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OTVendorAdapter.a.m55701c(this.f65525d, vendorItem, view);
                }
            });
            C19842g c19842g2 = this.f65540d;
            C19643c c19643c2 = this.f65541e.vlTitleTextProperty;
            TextView vendorName = c19842g2.f66430e;
            OTConfiguration oTConfiguration = this.f65542f;
            Intrinsics.checkNotNullExpressionValue(vendorName, "vendorName");
            C19721g.m55794b(vendorName, c19643c2, null, oTConfiguration, false, 2);
            ImageView showMore = c19842g2.f66428c;
            Intrinsics.checkNotNullExpressionValue(showMore, "showMore");
            C19573z.m55312E(showMore, this.f65541e.rightChevronColor);
            View view32 = c19842g2.f66431f;
            Intrinsics.checkNotNullExpressionValue(view32, "view3");
            C19573z.m55326l(view32, this.f65541e.dividerColor);
            m55703a(vendorItem);
        }

        /* renamed from: e */
        public final void m55705e(boolean z14) {
            SwitchCompat switchCompat = this.f65540d.f66429d;
            String str = z14 ? this.f65541e.toggleThumbOnColor : this.f65541e.toggleThumbOffColor;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "");
            C19573z.m55333s(switchCompat, this.f65541e.toggleTrackColor, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OTVendorAdapter(@NotNull VendorListData vendorListData, OTConfiguration oTConfiguration, @NotNull Function2<? super String, ? super Boolean, Unit> onItemToggleCheckedChange, @NotNull Function1<? super String, Unit> onItemClicked) {
        super(new OTVendorDiffCallBack());
        Intrinsics.checkNotNullParameter(vendorListData, "vendorListData");
        Intrinsics.checkNotNullParameter(onItemToggleCheckedChange, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.f65535d = vendorListData;
        this.f65536e = oTConfiguration;
        this.f65537f = onItemToggleCheckedChange;
        this.f65538g = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<VendorItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "currentList");
        holder.m55704b((VendorItem) CollectionsKt.m123365x0(currentList, i14), i14 == getItemCount() - 1);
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
        this.f65539h = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup parent, int i14) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflater = this.f65539h;
        if (layoutInflater == null) {
            Intrinsics.m123828w("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(C19617R.layout.ot_vendors_list_item, parent, false);
        int i15 = C19617R.id.legit_int_switchButton;
        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i15);
        if (switchCompat != null) {
            i15 = C19617R.id.show_more;
            ImageView imageView = (ImageView) viewInflate.findViewById(i15);
            if (imageView != null) {
                i15 = C19617R.id.switchButton;
                SwitchCompat switchCompat2 = (SwitchCompat) viewInflate.findViewById(i15);
                if (switchCompat2 != null) {
                    i15 = C19617R.id.vendor_name;
                    TextView textView = (TextView) viewInflate.findViewById(i15);
                    if (textView != null) {
                        i15 = C19617R.id.vendors_privacy_notice;
                        TextView textView2 = (TextView) viewInflate.findViewById(i15);
                        if (textView2 != null && (viewFindViewById = viewInflate.findViewById((i15 = C19617R.id.view3))) != null) {
                            i15 = C19617R.id.view_powered_by_logo;
                            TextView textView3 = (TextView) viewInflate.findViewById(i15);
                            if (textView3 != null) {
                                i15 = C19617R.id.vl_items;
                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i15);
                                if (relativeLayout != null) {
                                    C19842g c19842g = new C19842g((RelativeLayout) viewInflate, switchCompat, imageView, switchCompat2, textView, textView2, viewFindViewById, textView3, relativeLayout);
                                    Intrinsics.checkNotNullExpressionValue(c19842g, "inflate(inflater, parent, false)");
                                    return new a(c19842g, this.f65535d, this.f65536e, this.f65537f, this.f65538g);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i15)));
    }
}
