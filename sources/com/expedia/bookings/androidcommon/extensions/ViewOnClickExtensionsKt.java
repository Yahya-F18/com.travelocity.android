package com.expedia.bookings.androidcommon.extensions;

import android.view.View;
import com.expedia.bookings.utils.listener.DebounceOnClickListener;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: ViewOnClickExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\u0004\u001a\u00020\u0002*\u00020\u00002#\u0010\n\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a6\u0010\u000e\u001a\u00020\u0002*\u00020\u00002#\u0010\n\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Landroid/view/View;", "Lws3/x;", "", "observer", "subscribeOnClick", "(Landroid/view/View;Lws3/x;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", Defaults.ABLY_VERSION_PARAM, "handler", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "clearOnClickListener", "(Landroid/view/View;)V", "setOnClickListenerWithDebounce", "subscribeOnClickWithDebounce", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ViewOnClickExtensionsKt {
    public static final void clearOnClickListener(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnClickListener(null);
    }

    public static final void setOnClickListenerWithDebounce(@NotNull View view, @NotNull Function1<? super View, Unit> handler) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        view.setOnClickListener(new DebounceOnClickListener(handler, 0L, 2, null));
    }

    public static final void subscribeOnClick(@NotNull View view, @NotNull final InterfaceC80856x<Unit> observer) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.extensions.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewOnClickExtensionsKt.subscribeOnClick$lambda$0(observer, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeOnClick$lambda$0(InterfaceC80856x interfaceC80856x, View view) {
        interfaceC80856x.onNext(Unit.f159932a);
    }

    public static final void subscribeOnClickWithDebounce(@NotNull View view, @NotNull final InterfaceC80856x<Unit> observer) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        view.setOnClickListener(new DebounceOnClickListener(new Function1() { // from class: com.expedia.bookings.androidcommon.extensions.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewOnClickExtensionsKt.subscribeOnClickWithDebounce$lambda$2(observer, (View) obj);
            }
        }, 0L, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit subscribeOnClickWithDebounce$lambda$2(InterfaceC80856x interfaceC80856x, View view) {
        Unit unit = Unit.f159932a;
        interfaceC80856x.onNext(unit);
        return unit;
    }

    public static final void subscribeOnClick(@NotNull View view, @NotNull final Function1<? super View, Unit> handler) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.extensions.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                handler.invoke(view2);
            }
        });
    }
}
