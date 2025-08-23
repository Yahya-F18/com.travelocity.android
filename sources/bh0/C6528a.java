package bh0;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;

/* compiled from: RumAnonymousIdentifierManager.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lbh0/a;", "Luf0/j;", "", "Ljava/util/UUID;", "<init>", "()V", "model", "b", "(Ljava/lang/String;)Ljava/util/UUID;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bh0.a */
/* loaded from: classes17.dex */
public final class C6528a implements InterfaceC75585j<String, UUID> {
    @Override // uf0.InterfaceC75585j
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UUID mo28426a(@NotNull String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            return UUID.fromString(model);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
