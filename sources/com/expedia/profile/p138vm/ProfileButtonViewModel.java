package com.expedia.profile.p138vm;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q23.EnumC61882d;
import q23.InterfaceViewOnClickListenerC61881c;

/* compiled from: ProfileButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0017\u001a\u00020\u00162\u000e\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b(\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/profile/vm/ProfileButtonViewModel;", "Lq23/c;", "Landroid/view/View$OnClickListener;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "enabled", "Lq23/d;", OTUXParamsKeys.OT_UX_WIDTH, "", "badge", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "horizontalAlignment", "clickListener", "<init>", "(Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;ZLq23/d;Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/view/View$OnClickListener;)V", "Landroid/view/View;", "kotlin.jvm.PlatformType", "p0", "", "onClick", "(Landroid/view/View;)V", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getImage", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Z", "getEnabled", "()Z", "Lq23/d;", "getWidth", "()Lq23/d;", "Ljava/lang/String;", "getBadge", "()Ljava/lang/String;", "getAccessibility", "I", "getHorizontalAlignment", "()I", "Landroid/view/View$OnClickListener;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileButtonViewModel implements InterfaceViewOnClickListenerC61881c, View.OnClickListener {
    public static final int $stable = 8;
    private final CharSequence accessibility;
    private final String badge;

    @NotNull
    private final View.OnClickListener clickListener;
    private final boolean enabled;
    private final int horizontalAlignment;
    private final DrawableResource.ResIdHolder image;

    @NotNull
    private final CharSequence text;

    @NotNull
    private final EnumC61882d width;

    public ProfileButtonViewModel(@NotNull CharSequence text, DrawableResource.ResIdHolder resIdHolder, boolean z14, @NotNull EnumC61882d width, String str, CharSequence charSequence, int i14, @NotNull View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.text = text;
        this.image = resIdHolder;
        this.enabled = z14;
        this.width = width;
        this.badge = str;
        this.accessibility = charSequence;
        this.horizontalAlignment = i14;
        this.clickListener = clickListener;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public CharSequence getAccessibility() {
        return this.accessibility;
    }

    public String getBadge() {
        return this.badge;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public boolean getEnabled() {
        return this.enabled;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public int getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    public DrawableResource.ResIdHolder getImage() {
        return this.image;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    @Override // q23.InterfaceViewOnClickListenerC61881c
    @NotNull
    public EnumC61882d getWidth() {
        return this.width;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p04) {
        this.clickListener.onClick(p04);
    }

    public /* synthetic */ ProfileButtonViewModel(CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, boolean z14, EnumC61882d enumC61882d, String str, CharSequence charSequence2, int i14, View.OnClickListener onClickListener, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, resIdHolder, z14, enumC61882d, str, charSequence2, (i15 & 64) != 0 ? 17 : i14, onClickListener);
    }
}
