package com.expedia.flights.rateDetails.messagingcard;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: SplitTicketMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0011\u001a\u00020\n2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/SplitTicketMessagingCard;", "Lcom/expedia/android/design/component/UDSMessagingCard;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "fromPackages", "", "setupCardData", "(Z)V", "Lvt3/b;", "Lkotlin/Pair;", "", "splitTicketMessagingCardDataSubject", "setup", "(Lvt3/b;Z)V", "disposeSubscriptions", "()V", "Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SplitTicketMessagingCard extends UDSMessagingCard {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitTicketMessagingCard(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
    }

    public static /* synthetic */ void setup$default(SplitTicketMessagingCard splitTicketMessagingCard, C78332b c78332b, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        splitTicketMessagingCard.setup(c78332b, z14);
    }

    private final void setupCardData(final boolean fromPackages) {
        C78332b<Pair<String, String>> c78332b = this.splitTicketMessagingCardDataSubject;
        if (c78332b == null) {
            Intrinsics.m123828w("splitTicketMessagingCardDataSubject");
            c78332b = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = c78332b.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard.setupCardData.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                SplitTicketMessagingCard.this.setHeading(pair.m122970e());
                SplitTicketMessagingCard.this.setBody(pair.m122971f());
                SplitTicketMessagingCard.this.setVisibility(0);
                if (fromPackages) {
                    SplitTicketMessagingCard.this.highlightCard();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void disposeSubscriptions() {
        this.compositeDisposable.dispose();
    }

    public final void setup(@NotNull C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject, boolean fromPackages) {
        Intrinsics.checkNotNullParameter(splitTicketMessagingCardDataSubject, "splitTicketMessagingCardDataSubject");
        this.splitTicketMessagingCardDataSubject = splitTicketMessagingCardDataSubject;
        setupCardData(fromPackages);
    }
}
