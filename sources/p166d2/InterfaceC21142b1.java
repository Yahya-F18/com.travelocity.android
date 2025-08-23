package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p724x1.C81400d;

/* compiled from: VisualTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Ld2/b1;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ld2/z0;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.b1 */
/* loaded from: classes.dex */
public interface InterfaceC21142b1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f72896a;

    /* compiled from: VisualTransformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Ld2/b1$a;", "", "<init>", "()V", "Ld2/b1;", "b", "Ld2/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ld2/b1;", "getNone$annotations", "None", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.b1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f72896a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC21142b1 None = new InterfaceC21142b1() { // from class: d2.a1
            @Override // p166d2.InterfaceC21142b1
            /* renamed from: a */
            public final TransformedText mo28191a(C81400d c81400d) {
                return InterfaceC21142b1.Companion.m62059b(c81400d);
            }
        };

        /* renamed from: b */
        public static final TransformedText m62059b(C81400d c81400d) {
            return new TransformedText(c81400d, InterfaceC21154h0.INSTANCE.m62075a());
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC21142b1 m62060c() {
            return None;
        }
    }

    @NotNull
    /* renamed from: a */
    TransformedText mo28191a(@NotNull C81400d text);
}
