package js2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: AnalyticsEventTracker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljs2/a;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Lke/l;", "event", "", "additionalData", "", "isIncrementalAd", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;Ljava/lang/String;Z)V", "Lts2/a;", "playerEvents", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lts2/a;Ljava/lang/Integer;)V", "Ltz2/v;", "getTracking", "()Ltz2/v;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: js2.a */
/* loaded from: classes2.dex */
public final class C37953a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C37953a(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: b */
    public static /* synthetic */ void m113761b(C37953a c37953a, ClientSideAnalytics clientSideAnalytics, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        c37953a.m113762a(clientSideAnalytics, str, z14);
    }

    /* renamed from: a */
    public final void m113762a(ClientSideAnalytics event, String additionalData, boolean isIncrementalAd) {
        if (event != null) {
            String strM113784c = C37960h.m113784c(event.getReferrerId(), additionalData, isIncrementalAd);
            InterfaceC74590v interfaceC74590v = this.tracking;
            String linkName = event.getLinkName();
            vr0 eventType = event.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, strM113784c, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m113763c(@org.jetbrains.annotations.NotNull ts2.AbstractC74123a r8, java.lang.Integer r9) {
        /*
            r7 = this;
            java.lang.String r0 = "playerEvents"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8 instanceof ts2.AbstractC74123a.UisPrimeAnalyticsEvent
            if (r0 == 0) goto L4a
            if (r9 == 0) goto L2f
            int r9 = r9.intValue()
            r0 = r8
            ts2.a$b r0 = (ts2.AbstractC74123a.UisPrimeAnalyticsEvent) r0
            java.lang.String r0 = r0.getEventName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ":"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            if (r9 != 0) goto L2d
            goto L2f
        L2d:
            r1 = r9
            goto L37
        L2f:
            r9 = r8
            ts2.a$b r9 = (ts2.AbstractC74123a.UisPrimeAnalyticsEvent) r9
            java.lang.String r9 = r9.getEventName()
            goto L2d
        L37:
            tz2.v r0 = r7.tracking
            ts2.a$b r8 = (ts2.AbstractC74123a.UisPrimeAnalyticsEvent) r8
            java.lang.String r2 = r8.getLinkName()
            java.lang.String r3 = r8.getEventType()
            r5 = 8
            r6 = 0
            r4 = 0
            tz2.InterfaceC74590v.a.m234672f(r0, r1, r2, r3, r4, r5, r6)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: js2.C37953a.m113763c(ts2.a, java.lang.Integer):void");
    }
}
