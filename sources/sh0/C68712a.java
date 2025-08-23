package sh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AggregatingVitalMonitor.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsh0/a;", "Lsh0/m;", "<init>", "()V", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(D)V", "Lsh0/l;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "b", "(Lsh0/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "d", "(Lsh0/l;D)V", "D", "lastKnownSample", "", "Lsh0/k;", "Ljava/util/Map;", "listeners", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.a */
/* loaded from: classes17.dex */
public final class C68712a implements InterfaceC68724m {

    /* renamed from: a, reason: from kotlin metadata */
    public double lastKnownSample = Double.NaN;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC68723l, VitalInfo> listeners = new LinkedHashMap();

    @Override // sh0.InterfaceC68724m
    /* renamed from: a */
    public void mo214790a(@NotNull InterfaceC68723l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.remove(listener);
        }
    }

    @Override // sh0.InterfaceC68724m
    /* renamed from: b */
    public void mo214791b(@NotNull InterfaceC68723l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        double d14 = this.lastKnownSample;
        synchronized (this.listeners) {
            this.listeners.put(listener, VitalInfo.INSTANCE.m214816a());
            Unit unit = Unit.f159932a;
        }
        if (Double.isNaN(d14)) {
            return;
        }
        m214793d(listener, d14);
    }

    @Override // sh0.InterfaceC68725n
    /* renamed from: c */
    public void mo214792c(double value) {
        this.lastKnownSample = value;
        m214794e(value);
    }

    /* renamed from: d */
    public final void m214793d(InterfaceC68723l listener, double value) {
        VitalInfo vitalInfoM214816a = this.listeners.get(listener);
        if (vitalInfoM214816a == null) {
            vitalInfoM214816a = VitalInfo.INSTANCE.m214816a();
        }
        int sampleCount = vitalInfoM214816a.getSampleCount() + 1;
        VitalInfo vitalInfo = new VitalInfo(sampleCount, Math.min(value, vitalInfoM214816a.getMinValue()), Math.max(value, vitalInfoM214816a.getMaxValue()), ((vitalInfoM214816a.getSampleCount() * vitalInfoM214816a.getMeanValue()) + value) / sampleCount);
        listener.mo81080a(vitalInfo);
        synchronized (this.listeners) {
            this.listeners.put(listener, vitalInfo);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: e */
    public final void m214794e(double value) {
        synchronized (this.listeners) {
            try {
                Iterator<InterfaceC68723l> it = this.listeners.keySet().iterator();
                while (it.hasNext()) {
                    m214793d(it.next(), value);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
