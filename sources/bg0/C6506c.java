package bg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;
import yg0.InterfaceC85380b;

/* compiled from: TrackingConsentProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lbg0/c;", "Lbg0/a;", "Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "<init>", "(Lyg0/a;)V", "getConsent", "()Lyg0/a;", "", "b", "Lyg0/b;", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyg0/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "()V", "previous", "new", "e", "(Lyg0/a;Lyg0/a;)V", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "callbacks", "Lyg0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bg0.c */
/* loaded from: classes17.dex */
public final class C6506c implements InterfaceC6504a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<InterfaceC85380b> callbacks;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public volatile EnumC85379a consent;

    public C6506c(@NotNull EnumC85379a consent) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        this.callbacks = new LinkedList<>();
        this.consent = consent;
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: a */
    public synchronized void mo28319a(@NotNull InterfaceC85380b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.add(callback);
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: b */
    public synchronized void mo28320b(@NotNull EnumC85379a consent) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        if (consent == this.consent) {
            return;
        }
        EnumC85379a enumC85379a = this.consent;
        this.consent = consent;
        m28323e(enumC85379a, consent);
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: c */
    public synchronized void mo28321c(@NotNull InterfaceC85380b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.remove(callback);
    }

    @Override // bg0.InterfaceC6504a
    /* renamed from: d */
    public synchronized void mo28322d() {
        this.callbacks.clear();
    }

    /* renamed from: e */
    public final void m28323e(EnumC85379a previous, EnumC85379a enumC85379a) {
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((InterfaceC85380b) it.next()).mo236843e(previous, enumC85379a);
        }
    }

    @Override // bg0.InterfaceC6504a
    @NotNull
    public EnumC85379a getConsent() {
        return this.consent;
    }
}
