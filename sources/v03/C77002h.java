package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;
import x03.ClientInfoInput;
import x03.ContextInput;
import x03.DebugContextInput;
import x03.DeviceInput;
import x03.ExposureInput;
import x03.IdentityInput;

/* compiled from: ContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\"\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lv03/h;", "Lv03/g;", "Lt03/i;", "configuration", "<init>", "(Lt03/i;)V", "Lx03/i;", "contextInput", "()Lx03/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Lma/w0;", "Lx03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Lx03/f;", "b", "Lx03/h1;", "d", "Lt03/i;", "", "", "", "Ljava/util/Map;", "lastExposureInputs", "Lma/w0;", "debugContext", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v03.h */
/* loaded from: classes3.dex */
public final class C77002h implements InterfaceC77001g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71307i configuration;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Map<String, Integer> lastExposureInputs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<DebugContextInput> debugContext;

    public C77002h(@NotNull InterfaceC71307i configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        this.lastExposureInputs = C41077t.m123590j();
        this.debugContext = AbstractC46506w0.a.f186573b;
    }

    @Override // v03.InterfaceC77001g
    /* renamed from: a */
    public boolean mo241380a() {
        return !Intrinsics.m123810e(this.configuration.getExposureInputsProvider().getExposureInputs(), this.lastExposureInputs);
    }

    /* renamed from: b */
    public final AbstractC46506w0<ClientInfoInput> m241381b() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new ClientInfoInput(this.configuration.getApplicationName(), companion.m146519c(this.configuration.getApplicationVersion())));
    }

    /* renamed from: c */
    public final AbstractC46506w0<DebugContextInput> m241382c() {
        Map<String, Integer> exposureInputs = this.configuration.getExposureInputsProvider().getExposureInputs();
        this.lastExposureInputs = exposureInputs;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ArrayList arrayList = new ArrayList(exposureInputs.size());
        for (Map.Entry<String, Integer> entry : exposureInputs.entrySet()) {
            arrayList.add(new ExposureInput(entry.getValue().intValue(), entry.getKey()));
        }
        AbstractC46506w0<DebugContextInput> abstractC46506w0M146519c = companion.m146519c(new DebugContextInput(arrayList, null, 2, null));
        this.debugContext = abstractC46506w0M146519c;
        return abstractC46506w0M146519c;
    }

    @Override // v03.InterfaceC77001g
    @NotNull
    public ContextInput contextInput() {
        AbstractC46506w0<ClientInfoInput> abstractC46506w0M241381b = m241381b();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.configuration.getCurrency());
        DeviceInput deviceInput = new DeviceInput(this.configuration.getDeviceType());
        String locale = this.configuration.getLocale();
        int siteId = this.configuration.getSiteId();
        return new ContextInput(abstractC46506w0M241381b, abstractC46506w0M146519c, m241382c(), deviceInput, companion.m146519c(this.configuration.getEapId()), m241383d(), locale, null, siteId, null, 640, null);
    }

    /* renamed from: d */
    public final AbstractC46506w0<IdentityInput> m241383d() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new IdentityInput(companion.m146519c(this.configuration.getAuthenticationState()), this.configuration.getDuaid(), companion.m146519c(this.configuration.getExpUserId()), companion.m146519c(this.configuration.getTuid())));
    }
}
