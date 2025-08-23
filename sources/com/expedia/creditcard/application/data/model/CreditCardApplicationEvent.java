package com.expedia.creditcard.application.data.model;

import cu1.InterfaceC20688b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent;", "", "Navigate", "Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent$Navigate;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CreditCardApplicationEvent {

    /* compiled from: CreditCardApplicationEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent$Navigate;", "Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent;", "Lcu1/b;", "navEvent", "", "", "", "navExtras", "<init>", "(Lcu1/b;Ljava/util/Map;)V", "component1", "()Lcu1/b;", "component2", "()Ljava/util/Map;", "copy", "(Lcu1/b;Ljava/util/Map;)Lcom/expedia/creditcard/application/data/model/CreditCardApplicationEvent$Navigate;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcu1/b;", "getNavEvent", "Ljava/util/Map;", "getNavExtras", "ExtrasKey", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Navigate implements CreditCardApplicationEvent {
        public static final int $stable = 0;

        @NotNull
        public static final String WEB_VIEW_TITLE = "webViewTitle";

        @NotNull
        private final InterfaceC20688b navEvent;

        @NotNull
        private final Map<String, Object> navExtras;

        public Navigate(@NotNull InterfaceC20688b navEvent, @NotNull Map<String, ? extends Object> navExtras) {
            Intrinsics.checkNotNullParameter(navEvent, "navEvent");
            Intrinsics.checkNotNullParameter(navExtras, "navExtras");
            this.navEvent = navEvent;
            this.navExtras = navExtras;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Navigate copy$default(Navigate navigate, InterfaceC20688b interfaceC20688b, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                interfaceC20688b = navigate.navEvent;
            }
            if ((i14 & 2) != 0) {
                map = navigate.navExtras;
            }
            return navigate.copy(interfaceC20688b, map);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final InterfaceC20688b getNavEvent() {
            return this.navEvent;
        }

        @NotNull
        public final Map<String, Object> component2() {
            return this.navExtras;
        }

        @NotNull
        public final Navigate copy(@NotNull InterfaceC20688b navEvent, @NotNull Map<String, ? extends Object> navExtras) {
            Intrinsics.checkNotNullParameter(navEvent, "navEvent");
            Intrinsics.checkNotNullParameter(navExtras, "navExtras");
            return new Navigate(navEvent, navExtras);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigate)) {
                return false;
            }
            Navigate navigate = (Navigate) other;
            return Intrinsics.m123810e(this.navEvent, navigate.navEvent) && Intrinsics.m123810e(this.navExtras, navigate.navExtras);
        }

        @NotNull
        public final InterfaceC20688b getNavEvent() {
            return this.navEvent;
        }

        @NotNull
        public final Map<String, Object> getNavExtras() {
            return this.navExtras;
        }

        public int hashCode() {
            return (this.navEvent.hashCode() * 31) + this.navExtras.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigate(navEvent=" + this.navEvent + ", navExtras=" + this.navExtras + ")";
        }

        public /* synthetic */ Navigate(InterfaceC20688b interfaceC20688b, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC20688b, (i14 & 2) != 0 ? C41077t.m123590j() : map);
        }
    }
}
