package ng0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapperSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lng0/b;", "", "T", "Lig0/c;", "Lng0/a;", "eventMapper", "serializer", "<init>", "(Lng0/a;Lig0/c;)V", "model", "", "serialize", "(Ljava/lang/Object;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lng0/a;", "b", "Lig0/c;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ng0.b */
/* loaded from: classes17.dex */
public final class C55056b<T> implements InterfaceC34215c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC55055a<T> eventMapper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34215c<T> serializer;

    public C55056b(@NotNull InterfaceC55055a<T> eventMapper, @NotNull InterfaceC34215c<T> serializer) {
        Intrinsics.checkNotNullParameter(eventMapper, "eventMapper");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.eventMapper = eventMapper;
        this.serializer = serializer;
    }

    @Override // ig0.InterfaceC34215c
    public String serialize(@NotNull T model) {
        Intrinsics.checkNotNullParameter(model, "model");
        T map = this.eventMapper.map(model);
        if (map == null) {
            return null;
        }
        return this.serializer.serialize(map);
    }
}
