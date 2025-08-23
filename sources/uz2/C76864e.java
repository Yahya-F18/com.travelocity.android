package uz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.Error;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGResult.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a!\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0000*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "Lma/h0;", "Ljava/io/IOException;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/io/IOException;", "Luz2/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uz2.e */
/* loaded from: classes2.dex */
public final class C76864e {
    /* renamed from: a */
    public static final List<EGError> m240761a(List<Error> list) {
        List listM123527n;
        if (list == null) {
            return null;
        }
        List<Error> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (Error error : list2) {
            String message = error.getMessage();
            List<Error.Location> listM146424a = error.m146424a();
            if (listM146424a != null) {
                List<Error.Location> list3 = listM146424a;
                listM123527n = new ArrayList(C41064g.m123540y(list3, 10));
                for (Error.Location location : list3) {
                    listM123527n.add(new EGErrorLocation(location.getLine(), location.getCom.expedia.bookings.androidcommon.mojo.LayoutFlexConstants.DIR_VERTICAL java.lang.String()));
                }
            } else {
                listM123527n = null;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            Map<String, Object> mapM146426c = error.m146426c();
            if (mapM146426c == null) {
                mapM146426c = C41077t.m123590j();
            }
            arrayList.add(new EGError(message, listM123527n, mapM146426c));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final IOException m240762b(List<EGError> list) {
        EGError eGError;
        String message = (list == null || (eGError = (EGError) CollectionsKt.firstOrNull(list)) == null) ? null : eGError.getMessage();
        if (message == null) {
            message = "";
        }
        return new IOException(message);
    }

    @NotNull
    /* renamed from: c */
    public static final IOException m240763c(List<Error> list) {
        Error error;
        String message = (list == null || (error = (Error) CollectionsKt.firstOrNull(list)) == null) ? null : error.getMessage();
        if (message == null) {
            message = "";
        }
        return new IOException(message);
    }
}
