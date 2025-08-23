package com.expedia.hotels.infosite.details.content.roomOffers.detail.rateactionbutton;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelRoomRateActionButton.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR%\u0010#\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\b0\b0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R%\u0010'\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\b0\b0!8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&¨\u0006)"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/rateactionbutton/HotelRoomRateActionButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "showSoldOutButton", "()V", "hideSoldOutButton", "showBookButton", "", TextNodeElement.JSON_PROPERTY_TEXT, "setBookButtonText", "(Ljava/lang/String;)V", "Landroid/widget/Button;", "viewRoomButton$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getViewRoomButton", "()Landroid/widget/Button;", "viewRoomButton", "Lcom/expedia/android/design/component/UDSButton;", "bookButton$delegate", "getBookButton", "()Lcom/expedia/android/design/component/UDSButton;", "bookButton", "Lcom/eg/android/ui/components/TextView;", "soldOutButton$delegate", "getSoldOutButton", "()Lcom/eg/android/ui/components/TextView;", "soldOutButton", "Lvt3/b;", "kotlin.jvm.PlatformType", "viewRoomClickedSubject", "Lvt3/b;", "getViewRoomClickedSubject", "()Lvt3/b;", "bookButtonClickedSubject", "getBookButtonClickedSubject", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelRoomRateActionButton extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelRoomRateActionButton.class, "viewRoomButton", "getViewRoomButton()Landroid/widget/Button;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomRateActionButton.class, "bookButton", "getBookButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelRoomRateActionButton.class, "soldOutButton", "getSoldOutButton()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: bookButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bookButton;

    @NotNull
    private final C78332b<Unit> bookButtonClickedSubject;

    /* renamed from: soldOutButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty soldOutButton;

    /* renamed from: viewRoomButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewRoomButton;

    @NotNull
    private final C78332b<Unit> viewRoomClickedSubject;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelRoomRateActionButton(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewRoomButton = KotterKnifeKt.bindView(this, C15181R.id.view_room_button);
        this.bookButton = KotterKnifeKt.bindView(this, C15181R.id.hotel_book_button);
        this.soldOutButton = KotterKnifeKt.bindView(this, C15181R.id.sold_out_button);
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.viewRoomClickedSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.bookButtonClickedSubject = c78332bM246056c2;
        View.inflate(context, C15181R.layout.hotel_room_rate_action_button, this);
        ViewOnClickExtensionsKt.subscribeOnClick(getViewRoomButton(), c78332bM246056c);
        ViewOnClickExtensionsKt.subscribeOnClickWithDebounce(getBookButton(), c78332bM246056c2);
    }

    @NotNull
    public final UDSButton getBookButton() {
        return (UDSButton) this.bookButton.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final C78332b<Unit> getBookButtonClickedSubject() {
        return this.bookButtonClickedSubject;
    }

    @NotNull
    public final TextView getSoldOutButton() {
        return (TextView) this.soldOutButton.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final Button getViewRoomButton() {
        return (Button) this.viewRoomButton.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Unit> getViewRoomClickedSubject() {
        return this.viewRoomClickedSubject;
    }

    public final void hideSoldOutButton() {
        getSoldOutButton().setVisibility(8);
    }

    public final void setBookButtonText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getBookButton().setText(text);
    }

    public final void showBookButton() {
        if (getSoldOutButton().getVisibility() == 0) {
            showSoldOutButton();
            return;
        }
        getSoldOutButton().setVisibility(8);
        getViewRoomButton().setVisibility(8);
        getBookButton().setVisibility(0);
    }

    public final void showSoldOutButton() {
        getSoldOutButton().setVisibility(0);
        getViewRoomButton().setVisibility(8);
        getBookButton().setVisibility(8);
    }
}
