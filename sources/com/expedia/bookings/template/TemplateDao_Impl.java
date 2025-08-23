package com.expedia.bookings.template;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.room.C4732f;
import aw3.InterfaceC5604i;
import com.expedia.bookings.data.template.Template;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* loaded from: classes5.dex */
public final class TemplateDao_Impl implements TemplateDao {
    private final AbstractC4758x __db;
    private final AbstractC4742k<TemplateEntity> __insertionAdapterOfTemplateEntity;

    public TemplateDao_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfTemplateEntity = new AbstractC4742k<TemplateEntity>(abstractC4758x) { // from class: com.expedia.bookings.template.TemplateDao_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `TemplateEntity` (`uri`,`destination`,`expUserId`,`template`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull TemplateEntity templateEntity) {
                String json;
                interfaceC84915k.mo22656i(1, templateEntity.getUri());
                interfaceC84915k.mo22656i(2, templateEntity.getDestination());
                interfaceC84915k.mo22656i(3, templateEntity.getExpUserId());
                if (templateEntity.getTemplate() == null) {
                    json = null;
                } else {
                    TemplateConverter templateConverter = TemplateConverter.INSTANCE;
                    json = TemplateConverter.toJson(templateEntity.getTemplate());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(4);
                } else {
                    interfaceC84915k.mo22656i(4, json);
                }
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.bookings.template.TemplateDao
    public InterfaceC5604i<TemplateEntity> loadTemplate(String str, String str2, String str3) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TemplateEntity WHERE uri = ? AND destination = ? AND expUserId = ?", 3);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        c4723a0M22647b.mo22656i(3, str3);
        return C4732f.m22718a(this.__db, false, new String[]{"TemplateEntity"}, new Callable<TemplateEntity>() { // from class: com.expedia.bookings.template.TemplateDao_Impl.3
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TemplateEntity call() throws Exception {
                TemplateEntity templateEntity = null;
                Template templateFromJson = null;
                Cursor cursorM242635c = C77326b.m242635c(TemplateDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "uri");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "destination");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "expUserId");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "template");
                    if (cursorM242635c.moveToFirst()) {
                        String string = cursorM242635c.getString(iM242632d);
                        String string2 = cursorM242635c.getString(iM242632d2);
                        String string3 = cursorM242635c.getString(iM242632d3);
                        String string4 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                        if (string4 != null) {
                            templateFromJson = TemplateConverter.fromJson(string4);
                        }
                        templateEntity = new TemplateEntity(string, string2, string3, templateFromJson);
                    }
                    return templateEntity;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }

    @Override // com.expedia.bookings.template.TemplateDao
    public TemplateEntity readTemplate(String str, String str2, String str3) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TemplateEntity WHERE uri = ? AND destination = ? AND expUserId = ?", 3);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        c4723a0M22647b.mo22656i(3, str3);
        this.__db.assertNotSuspendingTransaction();
        TemplateEntity templateEntity = null;
        Template templateFromJson = null;
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "uri");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "destination");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "expUserId");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "template");
            if (cursorM242635c.moveToFirst()) {
                String string = cursorM242635c.getString(iM242632d);
                String string2 = cursorM242635c.getString(iM242632d2);
                String string3 = cursorM242635c.getString(iM242632d3);
                String string4 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                if (string4 != null) {
                    templateFromJson = TemplateConverter.fromJson(string4);
                }
                templateEntity = new TemplateEntity(string, string2, string3, templateFromJson);
            }
            return templateEntity;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // com.expedia.bookings.template.TemplateDao
    public Object saveTemplate(final TemplateEntity templateEntity, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.template.TemplateDao_Impl.2
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TemplateDao_Impl.this.__db.beginTransaction();
                try {
                    TemplateDao_Impl.this.__insertionAdapterOfTemplateEntity.insert((AbstractC4742k) templateEntity);
                    TemplateDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TemplateDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }
}
