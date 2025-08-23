package n33;

import ce0.C8015g;
import ce0.InterfaceC8017i;
import com.caverock.androidsvg.SVGParseException;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ee0.InterfaceC24630u;
import java.io.IOException;
import java.io.InputStream;
import ke0.C40275b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze0.C87149g;

/* compiled from: SvgDecoder.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln33/i;", "Lce0/i;", "Ljava/io/InputStream;", "Lze0/g;", "<init>", "()V", "source", "Lce0/g;", UrlParamsAndKeys.optionsParam, "", "d", "(Ljava/io/InputStream;Lce0/g;)Z", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lee0/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/InputStream;IILce0/g;)Lee0/u;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.i */
/* loaded from: classes3.dex */
public final class C53667i implements InterfaceC8017i<InputStream, C87149g> {
    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<C87149g> mo33024a(@NotNull InputStream source, int width, int height, @NotNull C8015g options) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(options, "options");
        try {
            C87149g c87149gMo168278a = C53663e.f214989a.mo168278a(source);
            if (width != Integer.MIN_VALUE) {
                c87149gMo168278a.m273548x(width);
            }
            if (height != Integer.MIN_VALUE) {
                c87149gMo168278a.m273545u(height);
            }
            return new C40275b(c87149gMo168278a);
        } catch (SVGParseException e14) {
            throw new IOException("Cannot load SVG from stream", e14);
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NotNull InputStream source, @NotNull C8015g options) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(options, "options");
        return true;
    }
}
