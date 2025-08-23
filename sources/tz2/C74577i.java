package tz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.DeviceInput;
import md0.IdentityInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ltz2/i;", "Ltz2/g;", "Ltz2/f;", "configuration", "<init>", "(Ltz2/f;)V", "Lmd0/u40;", "contextInput", "()Lmd0/u40;", "Lma/w0;", "Lmd0/z00;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/w0;", "Lmd0/ck1;", "b", "Ltz2/f;", "getConfiguration", "()Ltz2/f;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.i */
/* loaded from: classes2.dex */
public final class C74577i implements InterfaceC74575g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInputConfiguration configuration;

    public C74577i(@NotNull ContextInputConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
    }

    /* renamed from: a */
    public final AbstractC46506w0<ClientInfoInput> m234656a() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new ClientInfoInput(this.configuration.getApplicationName(), companion.m146519c(this.configuration.getApplicationVersion())));
    }

    /* renamed from: b */
    public final AbstractC46506w0<IdentityInput> m234657b() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return companion.m146519c(new IdentityInput(companion.m146519c(this.configuration.getAuthenticationState()), this.configuration.getDuaid(), companion.m146519c(this.configuration.getExpUserId()), companion.m146519c(this.configuration.getTuid())));
    }

    @Override // tz2.InterfaceC74575g
    @NotNull
    public ContextInput contextInput() {
        AbstractC46506w0<ClientInfoInput> abstractC46506w0M234656a = m234656a();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(this.configuration.getCurrency());
        DeviceInput deviceInput = new DeviceInput(this.configuration.getDeviceType());
        String locale = this.configuration.getLocale();
        int siteId = this.configuration.getSiteId();
        return new ContextInput(abstractC46506w0M234656a, abstractC46506w0M146519c, companion.m146519c(this.configuration.getDebugContextInput()), deviceInput, companion.m146519c(this.configuration.getEapId()), m234657b(), locale, null, siteId, companion.m146519c(this.configuration.getTpid()), 128, null);
    }
}
