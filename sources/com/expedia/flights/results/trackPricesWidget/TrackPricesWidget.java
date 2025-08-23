package com.expedia.flights.results.trackPricesWidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: TrackPricesWidget.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\b\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/TrackPricesWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "manager", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "setup", "", "setupSubscriptions", "makeToast", "stringRes", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TrackPricesWidget extends LinearLayout {
    public static final int $stable = 8;
    private TrackPricesManager manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackPricesWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C14424R.layout.track_prices_card, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeToast(int stringRes) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C14424R.layout.track_price_toast, (ViewGroup) findViewById(C14424R.id.track_price_toast_container));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) viewInflate.findViewById(C14424R.id.track_price_toast_text)).setText(getContext().getString(stringRes));
        Toast toast = new Toast(getContext());
        toast.setGravity(87, 0, 0);
        toast.setDuration(1);
        toast.setView(viewInflate);
        toast.show();
    }

    private final void setupSubscriptions() {
        TrackPricesManager trackPricesManager = this.manager;
        TrackPricesManager trackPricesManager2 = null;
        if (trackPricesManager == null) {
            Intrinsics.m123828w("manager");
            trackPricesManager = null;
        }
        trackPricesManager.setupSubscriptions();
        final Switch r04 = (Switch) findViewById(C14424R.id.track_price_switch);
        TrackPricesManager trackPricesManager3 = this.manager;
        if (trackPricesManager3 == null) {
            Intrinsics.m123828w("manager");
            trackPricesManager3 = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = trackPricesManager3.getTrackPriceSwitchState().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesWidget.setupSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                r04.setChecked(bool.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        TrackPricesManager trackPricesManager4 = this.manager;
        if (trackPricesManager4 == null) {
            Intrinsics.m123828w("manager");
            trackPricesManager4 = null;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, trackPricesManager4.getCompositeDisposable());
        TrackPricesManager trackPricesManager5 = this.manager;
        if (trackPricesManager5 == null) {
            Intrinsics.m123828w("manager");
            trackPricesManager5 = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe2 = trackPricesManager5.getCreateToast().subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.trackPricesWidget.TrackPricesWidget.setupSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                TrackPricesWidget trackPricesWidget = TrackPricesWidget.this;
                Intrinsics.m123812g(num);
                trackPricesWidget.makeToast(num.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        TrackPricesManager trackPricesManager6 = this.manager;
        if (trackPricesManager6 == null) {
            Intrinsics.m123828w("manager");
        } else {
            trackPricesManager2 = trackPricesManager6;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, trackPricesManager2.getCompositeDisposable());
        r04.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.flights.results.trackPricesWidget.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                TrackPricesWidget.setupSubscriptions$lambda$0(this.f52352a, compoundButton, z14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSubscriptions$lambda$0(TrackPricesWidget trackPricesWidget, CompoundButton compoundButton, boolean z14) {
        TrackPricesManager trackPricesManager = trackPricesWidget.manager;
        if (trackPricesManager == null) {
            Intrinsics.m123828w("manager");
            trackPricesManager = null;
        }
        trackPricesManager.subscribeToTrackPrices(z14);
    }

    public final void setup(@NotNull TrackPricesManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
        setupSubscriptions();
    }
}
