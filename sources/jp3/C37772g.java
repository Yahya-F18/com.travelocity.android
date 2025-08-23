package jp3;

import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import go3.InterfaceC30523b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mk3.AbstractC52411d;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52417j;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventGDTLogger.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Ljp3/g;", "Ljp3/h;", "Lgo3/b;", "Lmk3/j;", "transportFactoryProvider", "<init>", "(Lgo3/b;)V", "Ljp3/z;", "sessionEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljp3/z;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljp3/z;)[B", "Lgo3/b;", "b", "com.google.firebase-firebase-sessions"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: jp3.g */
/* loaded from: classes10.dex */
public final class C37772g implements InterfaceC37774h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC30523b<InterfaceC52417j> transportFactoryProvider;

    public C37772g(@NotNull InterfaceC30523b<InterfaceC52417j> transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    @Override // jp3.InterfaceC37774h
    /* renamed from: a */
    public void mo113142a(@NotNull SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        this.transportFactoryProvider.get().mo164866a("FIREBASE_APPQUALITY_SESSION", SessionEvent.class, C52410c.m164858b(TypeaheadConstants.RESPONSE_FORMAT), new InterfaceC52415h() { // from class: jp3.f
            @Override // mk3.InterfaceC52415h
            public final Object apply(Object obj) {
                return this.f145110a.m113143c((SessionEvent) obj);
            }
        }).mo164864a(AbstractC52411d.m164860f(sessionEvent));
    }

    /* renamed from: c */
    public final byte[] m113143c(SessionEvent value) {
        String strMo29342b = C37761a0.f145015a.m113089c().mo29342b(value);
        Intrinsics.checkNotNullExpressionValue(strMo29342b, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        Log.d("EventGDTLogger", "Session Event Type: " + value.getEventType().name());
        byte[] bytes = strMo29342b.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
