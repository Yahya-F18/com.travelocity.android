package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileUploadValidation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lre/gv;", "Lma/m0;", "", "errorBody", "errorHeader", "", "maxSize", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "g", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.gv, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class FileUploadValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorBody;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorHeader;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer maxSize;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String type;

    public FileUploadValidation(String str, @NotNull String errorHeader, Integer num, @NotNull String type) {
        Intrinsics.checkNotNullParameter(errorHeader, "errorHeader");
        Intrinsics.checkNotNullParameter(type, "type");
        this.errorBody = str;
        this.errorHeader = errorHeader;
        this.maxSize = num;
        this.type = type;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorBody() {
        return this.errorBody;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorHeader() {
        return this.errorHeader;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getMaxSize() {
        return this.maxSize;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadValidation)) {
            return false;
        }
        FileUploadValidation fileUploadValidation = (FileUploadValidation) other;
        return Intrinsics.m123810e(this.errorBody, fileUploadValidation.errorBody) && Intrinsics.m123810e(this.errorHeader, fileUploadValidation.errorHeader) && Intrinsics.m123810e(this.maxSize, fileUploadValidation.maxSize) && Intrinsics.m123810e(this.type, fileUploadValidation.type);
    }

    public int hashCode() {
        String str = this.errorBody;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.errorHeader.hashCode()) * 31;
        Integer num = this.maxSize;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "FileUploadValidation(errorBody=" + this.errorBody + ", errorHeader=" + this.errorHeader + ", maxSize=" + this.maxSize + ", type=" + this.type + ")";
    }
}
