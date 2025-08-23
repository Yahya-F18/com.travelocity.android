package gf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;

/* compiled from: DataStoreHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JM\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\r\u0010\u000eJO\u0010\u0012\u001a\u00020\f\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgf0/a;", "", "T", "", Element.JSON_PROPERTY_KEY, "data", "", "version", "Lgf0/c;", "callback", "Lig0/c;", "serializer", "", "b", "(Ljava/lang/String;Ljava/lang/Object;ILgf0/c;Lig0/c;)V", "Lgf0/b;", "Luf0/j;", "deserializer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;Lgf0/b;Luf0/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lgf0/c;)V", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gf0.a */
/* loaded from: classes17.dex */
public interface InterfaceC29783a {

    /* compiled from: DataStoreHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gf0.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m88837a(InterfaceC29783a interfaceC29783a, String str, InterfaceC29785c interfaceC29785c, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeValue");
            }
            if ((i14 & 2) != 0) {
                interfaceC29785c = null;
            }
            interfaceC29783a.mo88836c(str, interfaceC29785c);
        }
    }

    /* renamed from: a */
    <T> void mo88834a(@NotNull String key, Integer version, @NotNull InterfaceC29784b<T> callback, @NotNull InterfaceC75585j<String, T> deserializer);

    /* renamed from: b */
    <T> void mo88835b(@NotNull String key, @NotNull T data, int version, InterfaceC29785c callback, @NotNull InterfaceC34215c<T> serializer);

    /* renamed from: c */
    void mo88836c(@NotNull String key, InterfaceC29785c callback);
}
