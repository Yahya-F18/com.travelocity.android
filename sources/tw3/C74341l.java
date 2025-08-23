package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composers.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltw3/l;", "Ltw3/j;", "Ltw3/q;", "writer", "", "forceQuoting", "<init>", "(Ltw3/q;Z)V", "", Defaults.ABLY_VERSION_PARAM, "", "i", "(I)V", "", "j", "(J)V", "", "e", "(B)V", "", "l", "(S)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.l */
/* loaded from: classes11.dex */
public final class C74341l extends C74337j {

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74341l(@NotNull InterfaceC74351q writer, boolean z14) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.forceQuoting = z14;
    }

    @Override // tw3.C74337j
    /* renamed from: e */
    public void mo234238e(byte v14) {
        boolean z14 = this.forceQuoting;
        String strM122996l = UByte.m122996l(UByte.m122993b(v14));
        if (z14) {
            mo234247n(strM122996l);
        } else {
            m234244k(strM122996l);
        }
    }

    @Override // tw3.C74337j
    /* renamed from: i */
    public void mo234242i(int v14) {
        boolean z14 = this.forceQuoting;
        String unsignedString = Integer.toUnsignedString(UInt.m123016b(v14));
        if (z14) {
            mo234247n(unsignedString);
        } else {
            m234244k(unsignedString);
        }
    }

    @Override // tw3.C74337j
    /* renamed from: j */
    public void mo234243j(long v14) {
        boolean z14 = this.forceQuoting;
        String unsignedString = Long.toUnsignedString(ULong.m123039b(v14));
        if (z14) {
            mo234247n(unsignedString);
        } else {
            m234244k(unsignedString);
        }
    }

    @Override // tw3.C74337j
    /* renamed from: l */
    public void mo234245l(short v14) {
        boolean z14 = this.forceQuoting;
        String strM123066l = UShort.m123066l(UShort.m123063b(v14));
        if (z14) {
            mo234247n(strM123066l);
        } else {
            m234244k(strM123066l);
        }
    }
}
