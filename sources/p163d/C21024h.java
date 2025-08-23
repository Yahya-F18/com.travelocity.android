package p163d;

import androidx.core.app.C3733c;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p255g.AbstractC28646a;

/* compiled from: ActivityResultRegistry.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B1\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ld/h;", "I", "O", "Lf/b;", "Ld/a;", "launcher", "Ln0/d3;", "Lg/a;", "contract", "<init>", "(Ld/a;Ln0/d3;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "input", "Landroidx/core/app/c;", UrlParamsAndKeys.optionsParam, "b", "(Ljava/lang/Object;Landroidx/core/app/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld/a;", "Ln0/d3;", "activity-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d.h */
/* loaded from: classes.dex */
public final class C21024h<I, O> extends AbstractC26144b<I> {

    /* renamed from: c */
    public static final int f72527c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C21017a<I> launcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<AbstractC28646a<I, O>> contract;

    /* JADX WARN: Multi-variable type inference failed */
    public C21024h(@NotNull C21017a<I> c21017a, @NotNull InterfaceC53426d3<? extends AbstractC28646a<I, O>> interfaceC53426d3) {
        this.launcher = c21017a;
        this.contract = interfaceC53426d3;
    }

    @Override // p224f.AbstractC26144b
    /* renamed from: b */
    public void mo18042b(I input, C3733c options) {
        this.launcher.m61600a(input, options);
    }

    @Override // p224f.AbstractC26144b
    @Deprecated
    /* renamed from: c */
    public void mo18043c() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
