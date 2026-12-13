-- (type, code) 在未软删除的分组中唯一；软删除的记录保留历史数据，不参与唯一约束
CREATE UNIQUE INDEX IF NOT EXISTS uq_room_groups_type_code
    ON room_groups (type, code)
    WHERE deleted_at IS NULL;
