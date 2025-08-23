package p163d;

import androidx.core.app.C3733c;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import p224f.AbstractC26144b;

/* compiled from: ActivityResultRegistry.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0004R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ld/a;", "I", "", "<init>", "()V", "input", "Landroidx/core/app/c;", UrlParamsAndKeys.optionsParam, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Landroidx/core/app/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf/b;", "Lf/b;", "getLauncher", "()Lf/b;", "b", "(Lf/b;)V", "launcher", "activity-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d.a */
/* loaded from: classes.dex */
public final class C21017a<I> {

    /* renamed from: a, reason: from kotlin metadata */
    public AbstractC26144b<I> launcher;

    /* renamed from: a */
    public final void m61600a(I input, C3733c options) {
        Unit unit;
        AbstractC26144b<I> abstractC26144b = this.launcher;
        if (abstractC26144b != null) {
            abstractC26144b.mo18042b(input, options);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }

    /* renamed from: b */
    public final void m61601b(AbstractC26144b<I> abstractC26144b) {
        this.launcher = abstractC26144b;
    }

    /* renamed from: c */
    public final void m61602c() {
        Unit unit;
        AbstractC26144b<I> abstractC26144b = this.launcher;
        if (abstractC26144b != null) {
            abstractC26144b.mo18043c();
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
