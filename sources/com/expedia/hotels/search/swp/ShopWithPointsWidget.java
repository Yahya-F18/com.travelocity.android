package com.expedia.hotels.search.swp;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.UDSSwitch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: ShopWithPointsWidget.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001f\u0012\u0004\b#\u0010\u000f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\f¨\u0006$"}, m122960d2 = {"Lcom/expedia/hotels/search/swp/ShopWithPointsWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/search/swp/ShopWithPointsViewModel;", "shopWithPointsViewModel", "", "setCheckChangeListener", "(Lcom/expedia/hotels/search/swp/ShopWithPointsViewModel;)V", "bindViewModel", "onDestroy", "()V", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "Lcom/eg/android/ui/components/UDSSwitch;", "udsSwPSwitch$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getUdsSwPSwitch", "()Lcom/eg/android/ui/components/UDSSwitch;", "udsSwPSwitch", "Lcom/expedia/hotels/search/swp/ShopWithPointsViewModel;", "getShopWithPointsViewModel", "()Lcom/expedia/hotels/search/swp/ShopWithPointsViewModel;", "setShopWithPointsViewModel", "getShopWithPointsViewModel$annotations", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShopWithPointsWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ShopWithPointsWidget.class, "udsSwPSwitch", "getUdsSwPSwitch()Lcom/eg/android/ui/components/UDSSwitch;", 0))};
    public static final int $stable = 8;
    private final AttributeSet attrs;

    @NotNull
    private final C83961b compositeDisposable;
    private ShopWithPointsViewModel shopWithPointsViewModel;

    /* renamed from: udsSwPSwitch$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty udsSwPSwitch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopWithPointsWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.compositeDisposable = new C83961b();
        this.udsSwPSwitch = KotterKnifeKt.bindView(this, C15181R.id.uds_switch);
        View.inflate(context, C15181R.layout.widget_shop_with_points_with_card_view, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCheckChangeListener(final ShopWithPointsViewModel shopWithPointsViewModel) {
        getUdsSwPSwitch().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.hotels.search.swp.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                ShopWithPointsWidget.setCheckChangeListener$lambda$0(shopWithPointsViewModel, compoundButton, z14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCheckChangeListener$lambda$0(ShopWithPointsViewModel shopWithPointsViewModel, CompoundButton compoundButton, boolean z14) {
        shopWithPointsViewModel.getShopWithPointsToggleObservable().onNext(Boolean.valueOf(z14));
    }

    public final void bindViewModel(@NotNull final ShopWithPointsViewModel shopWithPointsViewModel) {
        Intrinsics.checkNotNullParameter(shopWithPointsViewModel, "shopWithPointsViewModel");
        this.compositeDisposable.mo25118a(ObservableViewExtensionsKt.subscribeVisibility(shopWithPointsViewModel.isShopWithPointsAvailableObservable(), this));
        getUdsSwPSwitch().setVisibility(0);
        InterfaceC83962c interfaceC83962cSubscribe = shopWithPointsViewModel.getSwpUdsToggleTextObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.swp.ShopWithPointsWidget.bindViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ShopWithPointsWidget.this.getUdsSwPSwitch().setLabel(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        setCheckChangeListener(shopWithPointsViewModel);
        InterfaceC83962c interfaceC83962cSubscribe2 = shopWithPointsViewModel.getSwpToggleSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.swp.ShopWithPointsWidget.bindViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) throws Resources.NotFoundException {
                ShopWithPointsWidget.this.getUdsSwPSwitch().setOnCheckedChangeListener(null);
                ShopWithPointsWidget.this.getUdsSwPSwitch().setChecked(bool.booleanValue());
                ShopWithPointsWidget.this.setCheckChangeListener(shopWithPointsViewModel);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        this.shopWithPointsViewModel = shopWithPointsViewModel;
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final ShopWithPointsViewModel getShopWithPointsViewModel() {
        return this.shopWithPointsViewModel;
    }

    @NotNull
    public final UDSSwitch getUdsSwPSwitch() {
        return (UDSSwitch) this.udsSwPSwitch.getValue(this, $$delegatedProperties[0]);
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
        ShopWithPointsViewModel shopWithPointsViewModel = this.shopWithPointsViewModel;
        if (shopWithPointsViewModel != null) {
            shopWithPointsViewModel.onDestroy();
        }
    }

    public final void setShopWithPointsViewModel(ShopWithPointsViewModel shopWithPointsViewModel) {
        this.shopWithPointsViewModel = shopWithPointsViewModel;
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }

    public static /* synthetic */ void getShopWithPointsViewModel$annotations() {
    }
}
