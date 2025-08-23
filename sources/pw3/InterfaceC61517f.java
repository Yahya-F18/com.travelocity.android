package pw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: SerialDescriptor.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u00188&X§\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u00108VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u001a\u0010%\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0016\u001a\u0004\b\"\u0010#R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0097\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0016\u001a\u0004\b&\u0010'¨\u0006*"}, m122960d2 = {"Lpw3/f;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lpw3/f;", "", "j", "(I)Z", "i", "()Ljava/lang/String;", "getSerialName$annotations", "()V", "serialName", "Lpw3/m;", "h", "()Lpw3/m;", "getKind$annotations", "kind", "b", "()Z", "isNullable$annotations", "isNullable", "isInline", "e", "()I", "getElementsCount$annotations", "elementsCount", "getAnnotations", "()Ljava/util/List;", "getAnnotations$annotations", "annotations", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw3.f */
/* loaded from: classes11.dex */
public interface InterfaceC61517f {

    /* compiled from: SerialDescriptor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw3.f$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static List<Annotation> m192116a(@NotNull InterfaceC61517f interfaceC61517f) {
            return C41063f.m123527n();
        }

        /* renamed from: b */
        public static boolean m192117b(@NotNull InterfaceC61517f interfaceC61517f) {
            return false;
        }

        /* renamed from: c */
        public static boolean m192118c(@NotNull InterfaceC61517f interfaceC61517f) {
            return false;
        }
    }

    /* renamed from: b */
    boolean mo192107b();

    /* renamed from: c */
    int mo192108c(@NotNull String name);

    @NotNull
    /* renamed from: d */
    InterfaceC61517f mo192109d(int index);

    /* renamed from: e */
    int getElementsCount();

    @NotNull
    /* renamed from: f */
    String mo192111f(int index);

    @NotNull
    /* renamed from: g */
    List<Annotation> mo192112g(int index);

    @NotNull
    List<Annotation> getAnnotations();

    @NotNull
    /* renamed from: h */
    AbstractC61524m mo192113h();

    @NotNull
    /* renamed from: i */
    String getSerialName();

    boolean isInline();

    /* renamed from: j */
    boolean mo192115j(int index);
}
