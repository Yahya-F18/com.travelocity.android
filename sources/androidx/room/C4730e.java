package androidx.room;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84912h;

/* compiled from: AutoClosingRoomOpenHelperFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/room/e;", "Ly7/h$c;", "delegate", "Landroidx/room/c;", "autoCloser", "<init>", "(Ly7/h$c;Landroidx/room/c;)V", "Ly7/h$b;", "configuration", "Landroidx/room/d;", "b", "(Ly7/h$b;)Landroidx/room/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly7/h$c;", "Landroidx/room/c;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.e */
/* loaded from: classes12.dex */
public final class C4730e implements InterfaceC84912h.c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84912h.c delegate;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4726c autoCloser;

    public C4730e(@NotNull InterfaceC84912h.c delegate, @NotNull C4726c autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
    }

    @Override // p767y7.InterfaceC84912h.c
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4728d mo22714a(@NotNull InterfaceC84912h.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C4728d(this.delegate.mo22714a(configuration), this.autoCloser);
    }
}
