package p058c9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p058c9.InterfaceC7640g;
import p173d9.InterfaceC21376d;

/* compiled from: Transacter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J<\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u001d\u0010\r\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u001d\u0010\u0011\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Lc9/i;", "Lc9/a;", "Lc9/g;", "Ld9/d;", "driver", "<init>", "(Ld9/d;)V", "R", "", "noEnclosing", "Lkotlin/Function1;", "Lc9/j;", "Lkotlin/ExtensionFunctionType;", "bodyWithReturn", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lc9/k;", "wrapperBody", "g", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c9.i */
/* loaded from: classes12.dex */
public abstract class AbstractC7642i extends AbstractC7634a implements InterfaceC7640g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7642i(@NotNull InterfaceC21376d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    @Override // p058c9.InterfaceC7640g
    /* renamed from: a */
    public <R> R mo31734a(boolean noEnclosing, @NotNull Function1<? super InterfaceC7643j<R>, ? extends R> bodyWithReturn) {
        Intrinsics.checkNotNullParameter(bodyWithReturn, "bodyWithReturn");
        return (R) m31750g(noEnclosing, bodyWithReturn);
    }

    /* renamed from: g */
    public final <R> R m31750g(boolean noEnclosing, Function1<? super C7644k<R>, ? extends R> wrapperBody) {
        R rInvoke;
        InterfaceC7640g.b value = getDriver().mo62752u0().getValue();
        InterfaceC7640g.b bVarM31737b = value.m31737b();
        if (bVarM31737b != null && noEnclosing) {
            throw new IllegalStateException("Already in a transaction");
        }
        Throwable th4 = null;
        try {
            value.m31749n(this);
            rInvoke = wrapperBody.invoke(new C7644k(value));
            try {
                value.m31748m(true);
            } catch (Throwable th5) {
                th4 = th5;
            }
        } catch (Throwable th6) {
            rInvoke = null;
            th4 = th6;
        }
        value.m31739d();
        return (R) m31726f(value, bVarM31737b, th4, rInvoke);
    }
}
