package org.daming.hoteler.service.impl;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.constants.RoomGroupErrorCodeConstants;
import org.daming.hoteler.pojo.RoomGroup;
import org.daming.hoteler.repository.jdbc.IRoomDao;
import org.daming.hoteler.repository.jdbc.IRoomGroupDao;
import org.daming.hoteler.service.IErrorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomGroupServiceImplTest {

    private static final String GROUP_ID = "0193b4c2-7f10-7a2b-8c3d-4e5f60718293";

    private static final String OPERATOR = "0193b4c2-7f10-7a2b-8c3d-4e5f60718294";

    @Mock
    private IRoomGroupDao roomGroupDao;

    @Mock
    private IRoomDao roomDao;

    @Mock
    private IErrorService errorService;

    private RoomGroupServiceImpl roomGroupService;

    @BeforeEach
    void setUp() {
        this.roomGroupService = new RoomGroupServiceImpl(roomGroupDao, roomDao);
        this.roomGroupService.setErrorService(errorService);
    }

    @Test
    void deleteShouldClearRoomsAndSoftDeleteGroup() {
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.roomGroupDao.delete(GROUP_ID, OPERATOR)).thenReturn(1);

        this.roomGroupService.delete(GROUP_ID, OPERATOR);

        verify(this.roomDao).clearGroupByGroupId(GROUP_ID, OPERATOR);
        verify(this.roomGroupDao).delete(GROUP_ID, OPERATOR);
    }

    @Test
    void deleteShouldThrowWhenGroupNotFound() {
        var notFound = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE, "not found");
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.empty());
        when(this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE))
                .thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.delete(GROUP_ID, OPERATOR));

        assertSame(notFound, thrown);
        verifyNoInteractions(this.roomDao);
    }

    @Test
    void deleteShouldThrowWhenGroupWasDeletedConcurrently() {
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        var notFound = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE, "not found");
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.roomGroupDao.delete(GROUP_ID, OPERATOR)).thenReturn(0);
        when(this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE))
                .thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.delete(GROUP_ID, OPERATOR));

        assertSame(notFound, thrown);
        verify(this.roomDao).clearGroupByGroupId(GROUP_ID, OPERATOR);
    }
}
