package bi3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: ViewIndexingTrigger.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0002\u0007\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lbi3/m;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "Lbi3/m$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbi3/m$b;)V", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "d", "Lbi3/m$b;", "onShakeListener", "e", "b", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: bi3.m */
/* loaded from: classes7.dex */
public final class C6617m implements SensorEventListener {

    /* renamed from: d, reason: from kotlin metadata */
    public b onShakeListener;

    /* compiled from: ViewIndexingTrigger.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lbi3/m$b;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.m$b */
    public interface b {
        /* renamed from: a */
        void mo28699a();
    }

    /* renamed from: a */
    public final void m28755a(b listener) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            this.onShakeListener = listener;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(@NotNull Sensor sensor, int accuracy) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(sensor, "sensor");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(@NotNull SensorEvent event) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            b bVar = this.onShakeListener;
            if (bVar == null) {
                return;
            }
            float[] fArr = event.values;
            double d14 = fArr[0] / 9.80665f;
            double d15 = fArr[1] / 9.80665f;
            double d16 = fArr[2] / 9.80665f;
            if (Math.sqrt((d14 * d14) + (d15 * d15) + (d16 * d16)) > 2.3d) {
                bVar.mo28699a();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
