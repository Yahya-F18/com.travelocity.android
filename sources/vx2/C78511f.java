package vx2;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lvx2/f;", "", "<init>", "()V", "", "value", "", "b", "(Z)V", "Law3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "mutableIsEnabled", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "isEnabled", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.f */
/* loaded from: classes2.dex */
public final class C78511f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsEnabled;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isEnabled;

    public C78511f() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this.mutableIsEnabled = interfaceC5597e0M25784a;
        this.isEnabled = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5625s0<Boolean> m246476a() {
        return this.isEnabled;
    }

    /* renamed from: b */
    public final void m246477b(boolean value) {
        this.mutableIsEnabled.setValue(Boolean.valueOf(value));
    }
}
