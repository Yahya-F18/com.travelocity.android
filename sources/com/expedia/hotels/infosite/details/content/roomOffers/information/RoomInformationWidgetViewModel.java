package com.expedia.hotels.infosite.details.content.roomOffers.information;

import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomInformationWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0011\u0010\u0013\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00160\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/content/roomOffers/information/RoomInformationWidgetViewModel;", "", PlaceTypes.ROOM, "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "<init>", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)V", "getRoom", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "gallery", "", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "getGallery", "()Ljava/util/List;", "roomHeading", "getRoomHeading", "roomSubHeading", "getRoomSubHeading", "roomDetailContent", "Lkotlin/Pair;", "getRoomDetailContent", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RoomInformationWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final HotelOffersResponse.HotelRoomResponse room;

    public RoomInformationWidgetViewModel(@NotNull HotelOffersResponse.HotelRoomResponse room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.room = room;
    }

    @NotNull
    public final List<HotelMedia> getGallery() {
        List listM123527n;
        HotelOffersResponse.RoomContent roomContent;
        List<HotelOffersResponse.Image> list;
        HotelOffersResponse.RoomInformation roomInformation = this.room.roomInformation;
        if (roomInformation == null || (roomContent = roomInformation.content) == null || (list = roomContent.roomGallery) == null) {
            listM123527n = null;
        } else {
            List<HotelOffersResponse.Image> list2 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            for (HotelOffersResponse.Image image : list2) {
                listM123527n.add(new HotelMedia(image.url, image.description));
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new ArrayList(listM123527n);
    }

    @NotNull
    public final HotelOffersResponse.HotelRoomResponse getRoom() {
        return this.room;
    }

    @NotNull
    public final List<Pair<String, String>> getRoomDetailContent() {
        HotelOffersResponse.RoomContent roomContent;
        HotelOffersResponse.RoomDetailSection roomDetailSection;
        HotelOffersResponse.RoomInformation roomInformation = this.room.roomInformation;
        List<HotelOffersResponse.RoomDetailContent> listM123527n = (roomInformation == null || (roomContent = roomInformation.content) == null || (roomDetailSection = roomContent.roomDetailSection) == null) ? null : roomDetailSection.roomDetailContentList;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List<HotelOffersResponse.RoomDetailContent> list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (HotelOffersResponse.RoomDetailContent roomDetailContent : list) {
            String str = roomDetailContent.heading;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            List<String> items = roomDetailContent.items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            String str3 = (String) CollectionsKt.firstOrNull(items);
            if (str3 != null) {
                str2 = str3;
            }
            arrayList.add(new Pair(str, str2));
        }
        return arrayList;
    }

    @NotNull
    public final String getRoomHeading() {
        HotelOffersResponse.RoomContent roomContent;
        HotelOffersResponse.RoomDetailSection roomDetailSection;
        HotelOffersResponse.RoomInformation roomInformation = this.room.roomInformation;
        String str = (roomInformation == null || (roomContent = roomInformation.content) == null || (roomDetailSection = roomContent.roomDetailSection) == null) ? null : roomDetailSection.heading;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getRoomSubHeading() {
        HotelOffersResponse.RoomContent roomContent;
        HotelOffersResponse.RoomDetailSection roomDetailSection;
        HotelOffersResponse.RoomInformation roomInformation = this.room.roomInformation;
        String str = (roomInformation == null || (roomContent = roomInformation.content) == null || (roomDetailSection = roomContent.roomDetailSection) == null) ? null : roomDetailSection.subHeading;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getToolbarTitle() {
        HotelOffersResponse.RoomInformation roomInformation = this.room.roomInformation;
        String str = roomInformation != null ? roomInformation.toolbarTitle : null;
        return str == null ? "" : str;
    }
}
