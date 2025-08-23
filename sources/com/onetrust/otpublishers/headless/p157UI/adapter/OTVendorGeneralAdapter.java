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
import com.onetrust.otpublishers.headless.databinding.C19839d;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorListData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.adapter.OTVendorGeneralAdapter;
import com.onetrust.otpublishers.headless.p157UI.extensions.C19721g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001.B|\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*RD\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-¨\u0006/"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "isGeneralToggleEnabled", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "isChecked", "", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Z", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.adapter.p0, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTVendorGeneralAdapter extends AbstractC4708n<VendorItem, a> {

    /* renamed from: d */
    @NotNull
    public final VendorListData f65661d;

    /* renamed from: e */
    public final OTConfiguration f65662e;

    /* renamed from: f */
    public final boolean f65663f;

    /* renamed from: g */
    @NotNull
    public final Function2<String, Boolean, Unit> f65664g;

    /* renamed from: h */
    @NotNull
    public final Function1<String, Unit> f65665h;

    /* renamed from: i */
    public LayoutInflater f65666i;

    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0084\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%RD\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "isGeneralToggleEnabled", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "isChecked", "", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Z)V", "configureColors", "()V", "configurePoweredByLogo", "configureSwitchToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)V", "isOn", "setToggleColor", "(Z)V", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "Z", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.adapter.p0$a */
    public static final class a extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d */
        @NotNull
        public final C19839d f65667d;

        /* renamed from: e */
        @NotNull
        public final VendorListData f65668e;

        /* renamed from: f */
        public final OTConfiguration f65669f;

        /* renamed from: g */
        public final boolean f65670g;

        /* renamed from: h */
        @NotNull
        public final Function2<String, Boolean, Unit> f65671h;

        /* renamed from: i */
        @NotNull
        public final Function1<String, Unit> f65672i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C19839d binding, @NotNull VendorListData vendorListData, OTConfiguration oTConfiguration, boolean z14, @NotNull Function2<? super String, ? super Boolean, Unit> onItemToggleCheckedChange, @NotNull Function1<? super String, Unit> onItemClicked) {
            super(binding.m56106a());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(vendorListData, "vendorListData");
            Intrinsics.checkNotNullParameter(onItemToggleCheckedChange, "onItemToggleCheckedChange");
            Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
            this.f65667d = binding;
            this.f65668e = vendorListData;
            this.f65669f = oTConfiguration;
            this.f65670g = z14;
            this.f65671h = onItemToggleCheckedChange;
            this.f65672i = onItemClicked;
        }

        /* renamed from: c */
        public static final void m55759c(a this$0, VendorItem vendorItem, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.f65672i.invoke(vendorItem.id);
        }

        /* renamed from: d */
        public static final void m55760d(a this$0, VendorItem item, CompoundButton compoundButton, boolean z14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.f65671h.invoke(item.id, Boolean.valueOf(z14));
            this$0.m55763e(z14);
        }

        /* renamed from: a */
        public final void m55761a(final VendorItem vendorItem) throws Resources.NotFoundException {
            SwitchCompat switchCompat = this.f65667d.f66403c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = vendorItem.consentState.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                m55763e(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                m55763e(false);
            } else if (iOrdinal == 2) {
                Intrinsics.checkNotNullExpressionValue(switchCompat, "");
                switchCompat.setVisibility(8);
            } else if (iOrdinal == 3) {
                switchCompat.setChecked(true);
                m55763e(true);
                switchCompat.setEnabled(false);
                switchCompat.setAlpha(0.5f);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.o0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                    OTVendorGeneralAdapter.a.m55760d(this.f65651a, vendorItem, compoundButton, z14);
                }
            });
            switchCompat.setContentDescription(this.f65668e.consentLabel);
        }

        /* renamed from: b */
        public final void m55762b(final VendorItem vendorItem, boolean z14) throws Resources.NotFoundException {
            C19839d c19839d = this.f65667d;
            RelativeLayout vlItems = c19839d.f66407g;
            Intrinsics.checkNotNullExpressionValue(vlItems, "vlItems");
            vlItems.setVisibility(!z14 ? 0 : 8);
            View view3 = c19839d.f66405e;
            Intrinsics.checkNotNullExpressionValue(view3, "view3");
            view3.setVisibility(!z14 ? 0 : 8);
            SwitchCompat switchButton = c19839d.f66403c;
            Intrinsics.checkNotNullExpressionValue(switchButton, "switchButton");
            switchButton.setVisibility((z14 || !this.f65670g) ? 8 : 0);
            TextView viewPoweredByLogo = c19839d.f66406f;
            Intrinsics.checkNotNullExpressionValue(viewPoweredByLogo, "viewPoweredByLogo");
            viewPoweredByLogo.setVisibility(z14 ? 0 : 8);
            if (z14 || vendorItem == null) {
                TextView textView = this.f65667d.f66406f;
                C19666x c19666x = this.f65668e.otPCUIProperty;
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
                C19721g.m55796d(textView, c19655m, this.f65669f);
                textView.setTextAlignment(C19573z.m55314G(textView.getContext()) ? 6 : 4);
                return;
            }
            ImageView gvShowMore = c19839d.f66402b;
            Intrinsics.checkNotNullExpressionValue(gvShowMore, "gvShowMore");
            gvShowMore.setVisibility(0);
            c19839d.f66404d.setText(vendorItem.name);
            c19839d.f66404d.setLabelFor(C19617R.id.switchButton);
            c19839d.f66407g.setOnClickListener(null);
            c19839d.f66407g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OTVendorGeneralAdapter.a.m55759c(this.f65645d, vendorItem, view);
                }
            });
            C19839d c19839d2 = this.f65667d;
            C19643c c19643c2 = this.f65668e.vlTitleTextProperty;
            TextView vendorName = c19839d2.f66404d;
            OTConfiguration oTConfiguration = this.f65669f;
            Intrinsics.checkNotNullExpressionValue(vendorName, "vendorName");
            C19721g.m55794b(vendorName, c19643c2, null, oTConfiguration, false, 2);
            ImageView gvShowMore2 = c19839d2.f66402b;
            Intrinsics.checkNotNullExpressionValue(gvShowMore2, "gvShowMore");
            C19573z.m55312E(gvShowMore2, this.f65668e.rightChevronColor);
            View view32 = c19839d2.f66405e;
            Intrinsics.checkNotNullExpressionValue(view32, "view3");
            C19573z.m55326l(view32, this.f65668e.dividerColor);
            m55761a(vendorItem);
        }

        /* renamed from: e */
        public final void m55763e(boolean z14) {
            SwitchCompat switchCompat = this.f65667d.f66403c;
            String str = z14 ? this.f65668e.toggleThumbOnColor : this.f65668e.toggleThumbOffColor;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "");
            C19573z.m55333s(switchCompat, this.f65668e.toggleTrackColor, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OTVendorGeneralAdapter(@NotNull VendorListData vendorListData, OTConfiguration oTConfiguration, boolean z14, @NotNull Function2<? super String, ? super Boolean, Unit> onItemToggleCheckedChange, @NotNull Function1<? super String, Unit> onItemClicked) {
        super(new OTVendorDiffCallBack());
        Intrinsics.checkNotNullParameter(vendorListData, "vendorListData");
        Intrinsics.checkNotNullParameter(onItemToggleCheckedChange, "onItemToggleCheckedChange");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.f65661d = vendorListData;
        this.f65662e = oTConfiguration;
        this.f65663f = z14;
        this.f65664g = onItemToggleCheckedChange;
        this.f65665h = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<VendorItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "currentList");
        holder.m55762b((VendorItem) CollectionsKt.m123365x0(currentList, i14), i14 == getItemCount() - 1);
    }

    @Override // androidx.recyclerview.widget.AbstractC4708n, androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return super.getItemCount() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(recyclerView.context)");
        this.f65666i = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(ViewGroup parent, int i14) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflater = this.f65666i;
        if (layoutInflater == null) {
            Intrinsics.m123828w("inflater");
            layoutInflater = null;
        }
        C19839d c19839dM56105b = C19839d.m56105b(layoutInflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(c19839dM56105b, "inflate(inflater, parent, false)");
        return new a(c19839dM56105b, this.f65661d, this.f65662e, this.f65663f, this.f65664g, this.f65665h);
    }
}
