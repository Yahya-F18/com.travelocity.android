package p173d9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;

/* compiled from: SqlSchema.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ld9/f;", "Ld9/b;", "", "T", "", "Ld9/d;", "driver", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld9/d;)Ld9/b;", "", "oldVersion", "newVersion", "", "Ld9/a;", "callbacks", "b", "(Ld9/d;JJ[Ld9/a;)Ld9/b;", "getVersion", "()J", "version", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d9.f */
/* loaded from: classes12.dex */
public interface InterfaceC21378f<T extends InterfaceC21374b<Unit>> {
    @NotNull
    /* renamed from: a */
    T mo62756a(@NotNull InterfaceC21376d driver);

    @NotNull
    /* renamed from: b */
    T mo62757b(@NotNull InterfaceC21376d driver, long oldVersion, long newVersion, @NotNull C21373a... callbacks);

    long getVersion();
}
